"""Tests de la función de abstracción sobre el modelo B-UML Team/Player (models/team_player.py).

El modelo se carga desde su archivo con load_model, igual que cualquier modelo .py B-UML, y se calcula
su función de abstracción una sola vez. Cada test compara una parte de ella con lo que se espera:
los valores esperados están al principio del archivo, escritos a mano a partir del modelo.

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

MODEL = os.path.join(HERE, "models", "team_player.py")

# ------------------------------------------------------------------ lo esperado del modelo
TEAM_ATTRIBUTE_GETTERS = {
    "championships_won": "getChampionships_won",
    "foundation_date": "getFoundation_date",
    "name": "getName",
}
PLAYER_ATTRIBUTE_GETTERS = {
    "birth_date": "getBirth_date",
    "name": "getName",
    "shirt_number": "getShirt_number",
}

TEAM_ROLE_GETTERS = {
    "starters": "getStarters",
    "substitutes": "getSubstitutes",
}
PLAYER_ROLE_GETTERS = {
    "starting_team": "getStarting_team",
    "substitute_team": "getSubstitute_team",
}

TEAM_ROLE_MULTIPLICITIES = {
    "starters": "11",
    "substitutes": "5..8",
}
PLAYER_ROLE_MULTIPLICITIES = {
    "starting_team": "0..1",
    "substitute_team": "0..1",
}


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class TeamPlayerAbstractionTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.model = function.load_model(MODEL)
        cls.abstraction = function.abstraction(cls.model)

    # ------------------------------------------------------------ ayudas
    def abstracted_class(self, name: str) -> dict:
        self.assertIn(name, self.abstraction["classes"], f"la clase {name} no está en la función de abstracción")
        return self.abstraction["classes"][name]

    def model_attribute_names(self, class_name: str) -> set:
        """Los atributos que la clase tiene en el modelo B-UML."""
        return {attr.name for attr in self.model.get_class_by_name(class_name).attributes}

    def attribute_getters(self, class_name: str) -> dict:
        return {name: spec["getter"] for name, spec in self.abstracted_class(class_name)["attributes"].items()}

    def role_getters(self, class_name: str) -> dict:
        return {role: spec["getter"] for role, spec in self.abstracted_class(class_name)["associations"].items()}

    def role_multiplicities(self, class_name: str) -> dict:
        return {role: spec["multiplicity"]
                for role, spec in self.abstracted_class(class_name)["associations"].items()}

    # ------------------------------------------------------------ atributos
    def test_team_attributes_are_found(self):
        """La función de abstracción tiene todos los atributos de Team del modelo, y ninguno más."""
        found = set(self.abstracted_class("Team")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Team"))
        self.assertEqual(found, set(TEAM_ATTRIBUTE_GETTERS))

    def test_player_attributes_are_found(self):
        found = set(self.abstracted_class("Player")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Player"))
        self.assertEqual(found, set(PLAYER_ATTRIBUTE_GETTERS))

    def test_team_attribute_getters(self):
        """Cada atributo de Team tiene el getter get<Atributo>."""
        self.assertEqual(self.attribute_getters("Team"), TEAM_ATTRIBUTE_GETTERS)

    def test_player_attribute_getters(self):
        self.assertEqual(self.attribute_getters("Player"), PLAYER_ATTRIBUTE_GETTERS)

    # ------------------------------------------------------------ relaciones
    def test_team_roles_are_found(self):
        """Team navega hacia sus titulares y sus suplentes."""
        self.assertEqual(set(self.abstracted_class("Team")["associations"]), set(TEAM_ROLE_GETTERS))

    def test_player_roles_are_found(self):
        """Player navega hacia el equipo del que es titular y hacia el equipo del que es suplente."""
        self.assertEqual(set(self.abstracted_class("Player")["associations"]), set(PLAYER_ROLE_GETTERS))

    def test_team_role_getters(self):
        self.assertEqual(self.role_getters("Team"), TEAM_ROLE_GETTERS)

    def test_player_role_getters(self):
        self.assertEqual(self.role_getters("Player"), PLAYER_ROLE_GETTERS)

    # ------------------------------------------------------------ multiplicidades
    def test_team_role_multiplicities(self):
        """11 titulares exactos ('11') y entre 5 y 8 suplentes ('5..8')."""
        self.assertEqual(self.role_multiplicities("Team"), TEAM_ROLE_MULTIPLICITIES)

    def test_player_role_multiplicities(self):
        """Un jugador es titular o suplente de a lo sumo un equipo."""
        self.assertEqual(self.role_multiplicities("Player"), PLAYER_ROLE_MULTIPLICITIES)


if __name__ == "__main__":
    unittest.main()
