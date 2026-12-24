"""Tests de la función de abstracción del modelo genérico ClassA/ClassB/ClassC.

    ClassA        ClassB (abstracta)        ClassC extiende ClassB

    ClassA.next     [0..1] <-> ClassA.previous (no navegable)   A_Next
    ClassA.children [0..*] <-> ClassA.parent   (no navegable)   A_Children
    ClassA.items    [2..3] <-> ClassB.owner    [1]              A_Items
    ClassB.targets  [0..*] <-> ClassC.sources  [1..*]           B_Targets
    ClassC.manager  [0..1] <-> ClassA.managed  (no navegable)   C_Manager

    $BESSER_HOME/venv/bin/python -m pytest test/python/abstraction/test_genericModel.py -v   (desde la raíz)
"""
from pathlib import Path

import jmespath
import pytest

function = pytest.importorskip("abstraction.abstraction_function", reason="BESSER no está instalado")

MODEL = Path(__file__).parent / "models" / "genericModel.json"
PYTHON_MODEL = Path(__file__).parent / "models" / "genericModel.py"     # el mismo modelo, en B-UML
ROLE_DATA = "[type, multiplicity, getter, opposite, association, inherited_from]"


# ---------------------------------------------------------------- 1. carga del modelo
@pytest.fixture(scope="module")
def get():
    """Carga el modelo y devuelve get(ruta), que lee un valor de su función de abstracción.
    Si la ruta no existe, get devuelve None."""
    abstraction = function.abstraction(function.load_model(str(MODEL)))
    return lambda path: jmespath.search(path, abstraction)


# ---------------------------------------------------------------- 2. claves y valores
def test_format_and_model_name(get):
    assert get("format") == "besser-abstraction/2.0"
    assert get("model") == "GenericModel"


def test_python_model_gives_the_same_abstraction(get):
    """El mismo modelo escrito como .py B-UML produce exactamente el mismo resultado."""
    assert function.abstraction(function.load_model(str(PYTHON_MODEL))) == get("@")     # @ es todo el JSON


def test_enumerations(get):
    assert get("enumerations") == {"Status": ["ACTIVE", "ARCHIVED", "INACTIVE"]}


def test_classes(get):
    """La enumeración no es una clase."""
    assert sorted(get("keys(classes)")) == ["ClassA", "ClassB", "ClassC"]


@pytest.mark.parametrize("name, abstract, extends", [
    ("ClassA", False, []),
    ("ClassB", True, []),
    ("ClassC", False, ["ClassB"]),
])
def test_abstract_and_extends(get, name, abstract, extends):
    assert get(f"classes.{name}.abstract") is abstract
    assert get(f"classes.{name}.extends") == extends


# Los métodos del modelo (describe, increment, ...) no aparecen como atributos
def test_class_a_attributes(get):
    assert get("classes.ClassA.attributes") == {
        "name": {"type": "str", "getter": "getName"},
        "count": {"type": "int", "getter": "getCount"},
        "ratio": {"type": "float", "getter": "getRatio"},
        "isEnabled": {"type": "bool", "getter": "getIsEnabled"},
        "createdAt": {"type": "date", "getter": "getCreatedAt"},
        "status": {"type": "Status", "getter": "getStatus"},
    }


def test_class_b_attributes(get):
    assert get("classes.ClassB.attributes") == {
        "code": {"type": "str", "getter": "getCode"},
        "weight": {"type": "float", "getter": "getWeight"},
    }


def test_class_c_attributes(get):
    """code y weight son heredados de ClassB."""
    assert get("classes.ClassC.attributes") == {
        "code": {"type": "str", "getter": "getCode"},
        "weight": {"type": "float", "getter": "getWeight"},
        "dueTime": {"type": "time", "getter": "getDueTime"},
        "lastUpdate": {"type": "datetime", "getter": "getLastUpdate"},
    }


def test_role_names(get):
    """Solo los roles navegables: previous, parent y managed no aparecen."""
    assert sorted(get("keys(classes.ClassA.associations)")) == ["children", "items", "next"]
    assert sorted(get("keys(classes.ClassB.associations)")) == ["owner", "targets"]
    assert sorted(get("keys(classes.ClassC.associations)")) == ["manager", "owner", "sources", "targets"]


@pytest.mark.parametrize("cls, role, expected", [
    ("ClassA", "next", ["ClassA", "0..1", "getNext", "previous", "A_Next", None]),
    ("ClassA", "children", ["ClassA", "0..*", "getChildren", "parent", "A_Children", None]),
    ("ClassA", "items", ["ClassB", "2..3", "getItems", "owner", "A_Items", None]),
    ("ClassB", "owner", ["ClassA", "1", "getOwner", "items", "A_Items", None]),
    ("ClassB", "targets", ["ClassC", "0..*", "getTargets", "sources", "B_Targets", None]),
    ("ClassC", "manager", ["ClassA", "0..1", "getManager", "managed", "C_Manager", None]),
    ("ClassC", "sources", ["ClassB", "1..*", "getSources", "targets", "B_Targets", None]),
    ("ClassC", "owner", ["ClassA", "1", "getOwner", "items", "A_Items", "ClassB"]),
    ("ClassC", "targets", ["ClassC", "0..*", "getTargets", "sources", "B_Targets", "ClassB"]),
])
def test_role(get, cls, role, expected):
    assert get(f"classes.{cls}.associations.{role}.{ROLE_DATA}") == expected
