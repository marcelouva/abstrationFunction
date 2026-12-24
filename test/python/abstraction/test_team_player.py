"""Tests de la función de abstracción del modelo Team/Player.

    Team(name: str, foundation_date: date, championships_won: int)
    Player(name: str, shirt_number: int, birth_date: date)

    Team.starters    [11]   <-> Player.starting_team   [0..1]   Team_Starters
    Team.substitutes [5..8] <-> Player.substitute_team [0..1]   Team_Substitutes

    $BESSER_HOME/venv/bin/python -m pytest test/python/abstraction/test_team_player.py -v   (desde la raíz)
"""
from pathlib import Path

import jmespath
import pytest

function = pytest.importorskip("abstraction.abstraction_function", reason="BESSER no está instalado")

MODEL = Path(__file__).parent / "models" / "team_player.py"
ROLE_DATA = "[type, multiplicity, getter, opposite, association, inherited_from]"


# ---------------------------------------------------------------- 1. carga del modelo
@pytest.fixture(scope="module")
def get():
    """Carga el modelo y devuelve get(ruta), que lee un valor de su función de abstracción.
    Si la ruta no existe, get devuelve None."""
    abstraction = function.abstraction(function.load_model(str(MODEL)))
    return lambda path: jmespath.search(path, abstraction)


# ---------------------------------------------------------------- 2. claves y valores
def test_team_attributes(get):
    assert get("classes.Team.attributes") == {
        "name": {"type": "str", "getter": "getName"},
        "foundation_date": {"type": "date", "getter": "getFoundation_date"},
        "championships_won": {"type": "int", "getter": "getChampionships_won"},
    }


def test_player_attributes(get):
    assert get("classes.Player.attributes") == {
        "name": {"type": "str", "getter": "getName"},
        "shirt_number": {"type": "int", "getter": "getShirt_number"},
        "birth_date": {"type": "date", "getter": "getBirth_date"},
    }


def test_role_names(get):
    assert sorted(get("keys(classes.Team.associations)")) == ["starters", "substitutes"]
    assert sorted(get("keys(classes.Player.associations)")) == ["starting_team", "substitute_team"]


@pytest.mark.parametrize("cls, role, expected", [
    ("Team", "starters", ["Player", "11", "getStarters", "starting_team", "Team_Starters", None]),
    ("Team", "substitutes", ["Player", "5..8", "getSubstitutes", "substitute_team", "Team_Substitutes", None]),
    ("Player", "starting_team", ["Team", "0..1", "getStarting_team", "starters", "Team_Starters", None]),
    ("Player", "substitute_team", ["Team", "0..1", "getSubstitute_team", "substitutes", "Team_Substitutes", None]),
])
def test_role(get, cls, role, expected):
    assert get(f"classes.{cls}.associations.{role}.{ROLE_DATA}") == expected
