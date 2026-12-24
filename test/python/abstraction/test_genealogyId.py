"""Tests de la función de abstracción del modelo genealogyId.

    abstract Person(id: int)
    Man, Woman extienden Person;  Adam extiende Man;  Eve extiende Woman

    Person.parents [0..*] <-> Person.children  (no navegable)   is_child_of
    Person.spouse  [0..1] <-> Person.spouse_of (no navegable)   is_coupled_with

Usa pytest y JMESPath (https://jmespath.org) para consultar el JSON. Desde la raíz del proyecto:

    $BESSER_HOME/venv/bin/python -m pytest test/python/abstraction/test_genealogyId.py -v
"""
from pathlib import Path

import jmespath
import pytest

function = pytest.importorskip("abstraction.abstraction_function", reason="BESSER no está instalado")

MODEL = Path(__file__).parent / "models" / "genealogyId.py"


# ---------------------------------------------------------------- 1. carga del modelo
@pytest.fixture(scope="module")
def get():
    """Carga el modelo y devuelve get(ruta), que lee un valor de su función de abstracción.
    Si la ruta no existe, get devuelve None."""
    abstraction = function.abstraction(function.load_model(str(MODEL)))
    return lambda path: jmespath.search(path, abstraction)


# ---------------------------------------------------------------- 2. claves y valores
def test_classes(get):
    assert sorted(get("keys(classes)")) == ["Adam", "Eve", "Man", "Person", "Woman"]


def test_only_person_is_abstract(get):
    assert get("classes.Person.abstract") is True
    for name in ["Adam", "Eve", "Man", "Woman"]:
        assert get(f"classes.{name}.abstract") is False


def test_hierarchy(get):
    assert get("classes.Person.extends") == []
    assert get("classes.Man.extends") == ["Person"]
    assert get("classes.Woman.extends") == ["Person"]
    assert get("classes.Adam.extends") == ["Man"]
    assert get("classes.Eve.extends") == ["Woman"]


@pytest.mark.parametrize("name", ["Adam", "Eve", "Man", "Person", "Woman"])
def test_attributes(get, name):
    assert get(f"classes.{name}.attributes") == {"id": {"type": "int", "getter": "getId"}}



@pytest.mark.parametrize("name", ["Adam", "Eve", "Man", "Person", "Woman"])
def test_roles(get, name):
    """Solo los roles navegables: children y spouse_of no aparecen."""
    assert sorted(get(f"keys(classes.{name}.associations)")) == ["parents", "spouse"]


@pytest.mark.parametrize("name", ["Adam", "Eve", "Man", "Person", "Woman"])
def test_parents(get, name):
    assert get(f"classes.{name}.associations.parents") == {
        "type": "Person",
        "multiplicity": "0..*",
        "getter": "getParents",
        "opposite": "children",
        "association": "is_child_of",
        "inherited_from": None if name == "Person" else "Person",
    }



@pytest.mark.parametrize("name", ["Adam", "Eve", "Man", "Person", "Woman"])
def test_spouse(get, name):
    assert get(f"classes.{name}.associations.spouse") == {
        "type": "Person",
        "multiplicity": "0..1",
        "getter": "getSpouse",
        "opposite": "spouse_of",
        "association": "is_coupled_with",
        "inherited_from": None if name == "Person" else "Person",
    }
