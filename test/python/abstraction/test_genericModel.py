"""Tests de la función de abstracción sobre el modelo genérico ClassA/ClassB/ClassC (models/genericModel.json).

El modelo es un proyecto .json del editor web de BESSER; se carga con load_model y se calcula su función de abstracción una sola vez. Lo esperado está
al principio, escrito a mano a partir del modelo; cada test mira una sola característica:

    clases        cuáles hay, abstract, extends
    enumeraciones literales ordenados
    atributos     tipos (primitivos y enumeración), getters, herencia; los métodos no aparecen
    roles         cuáles hay, getters, multiplicidades, opposite, asociación, inherited_from
    navegabilidad los extremos no navegables no aparecen; las dos autoasociaciones de ClassA

Necesitan BESSER importable (el python del entorno virtual de BESSER, o BESSER_HOME); si no está,
se omiten.

    $BESSER_HOME/venv/bin/python test/python/abstraction/test_genericModel.py -v   (desde la raíz)
"""
import os
import sys
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(os.path.dirname(os.path.dirname(HERE)))
sys.path.insert(0, os.path.join(ROOT, "src", "python"))

try:
    from abstraction import function
    HAS_BESSER = True
except ImportError:
    HAS_BESSER = False

MODEL = os.path.join(HERE, "models", "genericModel.json")
PYTHON_MODEL = os.path.join(HERE, "models", "genericModel.py")     # el mismo modelo, en B-UML

# ------------------------------------------------------------------ lo esperado del modelo
ENUMERATIONS = {"Status": ["ACTIVE", "ARCHIVED", "INACTIVE"]}

# clase -> (abstract, extends)
CLASSES = {
    "ClassA": (False, []),
    "ClassB": (True, []),
    "ClassC": (False, ["ClassB"]),
}

# clase -> {atributo: (tipo, getter)}; ClassC hereda code y weight de ClassB
ATTRIBUTES = {
    "ClassA": {
        "name": ("str", "getName"),
        "count": ("int", "getCount"),
        "ratio": ("float", "getRatio"),
        "isEnabled": ("bool", "getIsEnabled"),
        "createdAt": ("date", "getCreatedAt"),
        "status": ("Status", "getStatus"),
    },
    "ClassB": {
        "code": ("str", "getCode"),
        "weight": ("float", "getWeight"),
    },
    "ClassC": {
        "code": ("str", "getCode"),
        "weight": ("float", "getWeight"),
        "dueTime": ("time", "getDueTime"),
        "lastUpdate": ("datetime", "getLastUpdate"),
    },
}

# clase -> {rol: (tipo, multiplicidad, getter, opposite, asociación, inherited_from)}
ROLES = {
    "ClassA": {
        "next": ("ClassA", "0..1", "getNext", "previous", "A_Next", None),
        "children": ("ClassA", "0..*", "getChildren", "parent", "A_Children", None),
        "items": ("ClassB", "2..3", "getItems", "owner", "A_Items", None),
    },
    "ClassB": {
        "owner": ("ClassA", "1", "getOwner", "items", "A_Items", None),
        "targets": ("ClassC", "0..*", "getTargets", "sources", "B_Targets", None),
    },
    "ClassC": {
        "manager": ("ClassA", "0..1", "getManager", "managed", "C_Manager", None),
        "sources": ("ClassB", "1..*", "getSources", "targets", "B_Targets", None),
        "owner": ("ClassA", "1", "getOwner", "items", "A_Items", "ClassB"),
        "targets": ("ClassC", "0..*", "getTargets", "sources", "B_Targets", "ClassB"),
    },
}

NOT_NAVIGABLE = ["previous", "parent", "managed"]          # extremos que ninguna clase puede leer
METHODS = ["describe", "increment", "compute", "reset", "rename"]


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class GenericModelAbstractionTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.abstraction = function.abstraction(function.load_model(MODEL))
        cls.classes = cls.abstraction["classes"]

    # ------------------------------------------------------------ ayudas
    def attributes(self, class_name: str) -> dict:
        """{atributo: (tipo, getter)} de la función de abstracción."""
        return {name: (a["type"], a["getter"]) for name, a in self.classes[class_name]["attributes"].items()}

    def roles(self, class_name: str) -> dict:
        """{rol: (tipo, multiplicidad, getter, opposite, asociación, inherited_from)}."""
        return {role: (r["type"], r["multiplicity"], r["getter"], r["opposite"], r["association"],
                       r["inherited_from"])
                for role, r in self.classes[class_name]["associations"].items()}

    # ------------------------------------------------------------ modelo y clases
    def test_format_and_model_name(self):
        self.assertEqual(self.abstraction["format"], function.FORMAT)
        self.assertEqual(self.abstraction["model"], "GenericModel")

    def test_python_model_gives_the_same_abstraction(self):
        """El mismo modelo escrito como .py B-UML produce exactamente el mismo resultado."""
        self.assertEqual(function.abstraction(function.load_model(PYTHON_MODEL)), self.abstraction)

    def test_enumerations(self):
        """Los literales se escriben ordenados."""
        self.assertEqual(self.abstraction["enumerations"], ENUMERATIONS)

    def test_classes(self):
        """Están las tres clases (la enumeración no es una clase), con abstract y extends."""
        found = {name: (c["abstract"], c["extends"]) for name, c in self.classes.items()}
        self.assertEqual(found, CLASSES)

    # ------------------------------------------------------------ atributos
    def test_attributes(self):
        """Tipo y getter de cada atributo, propios y heredados."""
        for class_name, expected in ATTRIBUTES.items():
            with self.subTest(clase=class_name):
                self.assertEqual(self.attributes(class_name), expected)

    def test_getters_keep_camel_case(self):
        """get + primera letra en mayúscula: getIsEnabled, no getIsenabled."""
        self.assertEqual(self.attributes("ClassA")["isEnabled"][1], "getIsEnabled")

    def test_methods_are_not_attributes(self):
        for class_name in CLASSES:
            with self.subTest(clase=class_name):
                self.assertFalse(set(METHODS) & set(self.classes[class_name]["attributes"]))

    # ------------------------------------------------------------ roles
    def test_roles(self):
        """Todos los datos de cada rol navegable, propios y heredados."""
        for class_name, expected in ROLES.items():
            with self.subTest(clase=class_name):
                self.assertEqual(self.roles(class_name), expected)

    def test_multiplicities(self):
        """'0..1', '1', '2..3', '0..*' (el * del modelo) y '1..*'."""
        found = {r["multiplicity"] for c in self.classes.values() for r in c["associations"].values()}
        self.assertEqual(found, {"0..1", "1", "2..3", "0..*", "1..*"})

    def test_inherited_roles_name_their_ancestor(self):
        """ClassC lee con los getters de ClassB los roles que hereda de ella."""
        inherited = {role: r["inherited_from"] for role, r in self.classes["ClassC"]["associations"].items()
                     if r["inherited_from"]}
        self.assertEqual(inherited, {"owner": "ClassB", "targets": "ClassB"})

    # ------------------------------------------------------------ navegabilidad
    def test_recursive_one_way_associations(self):
        """Las dos autoasociaciones de ClassA se leen sólo en el sentido navegable."""
        recursive = {role for role, r in self.classes["ClassA"]["associations"].items() if r["type"] == "ClassA"}
        self.assertEqual(recursive, {"next", "children"})

    def test_not_navigable_ends_are_absent(self):
        for class_name in CLASSES:
            with self.subTest(clase=class_name):
                self.assertFalse(set(NOT_NAVIGABLE) & set(self.classes[class_name]["associations"]))

    def test_one_way_association_is_only_on_its_source(self):
        """C_Manager es navegable sólo de ClassC a ClassA: ClassA no tiene un rol hacia ClassC."""
        self.assertIn("manager", self.classes["ClassC"]["associations"])
        self.assertNotIn("ClassC", {r["type"] for r in self.classes["ClassA"]["associations"].values()})


if __name__ == "__main__":
    unittest.main()
