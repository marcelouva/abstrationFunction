"""Tests de la función de abstracción sobre el modelo genealogyId (models/genealogyId.json).

El modelo es un proyecto .json del editor web de BESSER; se carga con load_model y se calcula su
función de abstracción una sola vez. Los valores esperados están al principio del archivo, escritos a
mano a partir del modelo:

    abstract Person(id: int)
    Man extends Person      Woman extends Person
    Adam extends Man        Eve extends Woman

    Person.parents [0..*] (navegable) <-> Person.children  [0..*] (no navegable)   is_child_of
    Person.spouse  [0..1] (navegable) <-> Person.spouse_of [0..1] (no navegable)   is_coupled_with

Necesitan BESSER importable (el python del entorno virtual de BESSER, o BESSER_HOME); si no está,
se omiten.

    $BESSER_HOME/venv/bin/python -m unittest discover -s test/python/abstraction -v   (desde la raíz)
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

MODEL = os.path.join(HERE, "models", "genealogyId.json")

# ------------------------------------------------------------------ lo esperado del modelo
SUBCLASSES = ("Man", "Woman", "Adam", "Eve")

EXTENDS = {
    "Person": [],
    "Man": ["Person"],
    "Woman": ["Person"],
    "Adam": ["Man"],
    "Eve": ["Woman"],
}

ATTRIBUTE_GETTERS = {"id": "getId"}            # declarado en Person; lo heredan todas las subclases

ROLE_GETTERS = {
    "parents": "getParents",
    "spouse": "getSpouse",
}

# relaciones Person - Person: los dos roles navegables, cada uno con todo lo que dice la abstracción
PERSON_ROLES = {
    "parents": {
        "type": "Person",
        "multiplicity": "0..*",
        "getter": "getParents",
        "opposite": "children",
        "association": "is_child_of",
        "inherited_from": None,
    },
    "spouse": {
        "type": "Person",
        "multiplicity": "0..1",
        "getter": "getSpouse",
        "opposite": "spouse_of",
        "association": "is_coupled_with",
        "inherited_from": None,
    },
}

NON_NAVIGABLE_ENDS = ("children", "spouse_of")


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class GenealogyIdAbstractionTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.model = function.load_model(MODEL)
        cls.abstraction = function.abstraction(cls.model)

    # ------------------------------------------------------------ ayudas
    def abstracted_class(self, name: str) -> dict:
        self.assertIn(name, self.abstraction["classes"], f"la clase {name} no está en la función de abstracción")
        return self.abstraction["classes"][name]

    def model_attribute_names(self, class_name: str) -> set:
        """Los atributos que la clase declara en el modelo B-UML."""
        return {attr.name for attr in self.model.get_class_by_name(class_name).attributes}

    def attribute_getters(self, class_name: str) -> dict:
        return {name: spec["getter"] for name, spec in self.abstracted_class(class_name)["attributes"].items()}

    def role_getters(self, class_name: str) -> dict:
        return {role: spec["getter"] for role, spec in self.abstracted_class(class_name)["associations"].items()}

    def assert_getters(self, class_name: str):
        """La clase lee id, parents y spouse con los mismos getters que Person."""
        self.assertEqual(self.attribute_getters(class_name), ATTRIBUTE_GETTERS)
        self.assertEqual(self.role_getters(class_name), ROLE_GETTERS)

    # ------------------------------------------------------------ clases
    def test_all_classes_are_found(self):
        self.assertEqual(set(self.abstraction["classes"]), set(EXTENDS))

    def test_hierarchy(self):
        """Person es abstracta; cada subclase extiende a su padre directo."""
        self.assertTrue(self.abstracted_class("Person")["abstract"])
        for name, parents in EXTENDS.items():
            with self.subTest(clase=name):
                self.assertEqual(self.abstracted_class(name)["extends"], parents)
                if name != "Person":
                    self.assertFalse(self.abstracted_class(name)["abstract"])

    # ------------------------------------------------------------ atributos de Person
    def test_person_attributes_are_found(self):
        """La función de abstracción tiene todos los atributos de Person del modelo, y ninguno más."""
        found = set(self.abstracted_class("Person")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Person"))
        self.assertEqual(found, set(ATTRIBUTE_GETTERS))

    def test_person_attribute_getters(self):
        self.assertEqual(self.attribute_getters("Person"), ATTRIBUTE_GETTERS)

    # ------------------------------------------------------------ relaciones Person - Person
    def test_person_roles_are_found(self):
        """Person navega hacia sus padres y hacia su cónyuge."""
        self.assertEqual(set(self.abstracted_class("Person")["associations"]), set(PERSON_ROLES))

    def test_person_roles(self):
        """Cada rol de Person, completo: tipo, multiplicidad, getter, opuesto, asociación y origen."""
        self.assertEqual(self.abstracted_class("Person")["associations"], PERSON_ROLES)

    def test_person_roles_point_to_person(self):
        """Las dos relaciones son de Person con Person."""
        for role, spec in self.abstracted_class("Person")["associations"].items():
            with self.subTest(rol=role):
                self.assertEqual(spec["type"], "Person")

    def test_person_role_getters(self):
        self.assertEqual(self.role_getters("Person"), ROLE_GETTERS)

    def test_person_role_multiplicities(self):
        """Muchos padres ('0..*') y a lo sumo un cónyuge ('0..1')."""
        roles = self.abstracted_class("Person")["associations"]
        self.assertEqual({role: spec["multiplicity"] for role, spec in roles.items()},
                         {"parents": "0..*", "spouse": "0..1"})

    def test_person_role_opposites(self):
        """El opuesto de cada rol es el otro extremo de la misma asociación, aunque no sea navegable."""
        roles = self.abstracted_class("Person")["associations"]
        self.assertEqual({role: (spec["opposite"], spec["association"]) for role, spec in roles.items()},
                         {"parents": ("children", "is_child_of"), "spouse": ("spouse_of", "is_coupled_with")})

    def test_non_navigable_ends_are_not_roles(self):
        """children y spouse_of no son navegables: ninguna clase los lee con un getter."""
        for name in EXTENDS:
            for end in NON_NAVIGABLE_ENDS:
                with self.subTest(clase=name, extremo=end):
                    self.assertNotIn(end, self.abstracted_class(name)["associations"])

    # ------------------------------------------------------------ getters desde las subclases
    def test_man_getters(self):
        self.assert_getters("Man")

    def test_woman_getters(self):
        self.assert_getters("Woman")

    def test_adam_getters(self):
        """Adam hereda de Person a través de Man."""
        self.assert_getters("Adam")

    def test_eve_getters(self):
        """Eve hereda de Person a través de Woman."""
        self.assert_getters("Eve")

    def test_subclass_roles_are_inherited_from_person(self):
        """En las subclases, los roles son los de Person, marcados como heredados de Person
        (también en Adam y Eve, que no extienden a Person directamente)."""
        expected = {role: dict(spec, inherited_from="Person") for role, spec in PERSON_ROLES.items()}
        for name in SUBCLASSES:
            with self.subTest(clase=name):
                self.assertEqual(self.abstracted_class(name)["associations"], expected)


if __name__ == "__main__":
    unittest.main()
