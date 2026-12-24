"""Tests del formato de la función de abstracción y de la línea de comandos, con el modelo models/sample.py.

    $BESSER_HOME/venv/bin/python -m pytest test/python/abstraction/test_function.py -v   (desde la raíz)
"""
import json
from pathlib import Path

import jmespath
import pytest

function = pytest.importorskip("abstraction.abstraction_function", reason="BESSER no está instalado")
from abstraction.__main__ import main  # noqa: E402

MODEL = str(Path(__file__).parent / "models" / "sample.py")


# ---------------------------------------------------------------- resultado esperado completo
def role(type_, multiplicity, getter, opposite, association, inherited_from=None):
    return {"type": type_, "multiplicity": multiplicity, "getter": getter, "opposite": opposite,
            "association": association, "inherited_from": inherited_from}


PERSON_ATTRIBUTES = {"check_in": {"type": "str", "getter": "getCheck_in"},
                     "name": {"type": "str", "getter": "getName"}}

EXPECTED = {
    "enumerations": {"Status": {"implemented_by": "Status.java", "literals": ["closed", "open"]}},
    "classes": {
        "Booking": {
            "implemented_by": "Booking.java",
            "abstract": False,
            "extends": [],
            "attributes": {"status": {"type": "Status", "getter": "getStatus"}},
            "associations": {
                "booking_contact": role("Person", "1", "getBooking_contact", "bookings", "Booking_Person"),
                "room": role("Room", "1", "getRoom", "reservations", "Booking_Room"),
            },
        },
        "Man": {
            "implemented_by": "Man.java",
            "abstract": False,
            "extends": ["Person"],
            "attributes": {"age": {"type": "int", "getter": "getAge"}, **PERSON_ATTRIBUTES},
            "associations": {
                "bookings": role("Booking", "0..*", "getBookings", "booking_contact", "Booking_Person", "Person"),
                "children": role("Person", "0..*", "getChildren", "parents", "is_child_of", "Person"),
                "parents": role("Person", "0..*", "getParents", "children", "is_child_of", "Person"),
                "spouse": role("Person", "0..1", "getSpouse", "spouse_of", "is_coupled_with", "Person"),
            },
        },
        "Person": {
            "implemented_by": "Person.java",
            "abstract": True,
            "extends": [],
            "attributes": PERSON_ATTRIBUTES,
            "associations": {
                "bookings": role("Booking", "0..*", "getBookings", "booking_contact", "Booking_Person"),
                "children": role("Person", "0..*", "getChildren", "parents", "is_child_of"),
                "parents": role("Person", "0..*", "getParents", "children", "is_child_of"),
                "spouse": role("Person", "0..1", "getSpouse", "spouse_of", "is_coupled_with"),
            },
        },
        "Room": {"implemented_by": "Room.java", "abstract": False, "extends": [], "attributes": {}, "associations": {}},
    },
}


# ---------------------------------------------------------------- 1. carga del modelo
@pytest.fixture(scope="module")
def abstraction():
    return function.abstraction(function.load_model(MODEL))


@pytest.fixture(scope="module")
def get(abstraction):
    """get(ruta) lee un valor de la función de abstracción con JMESPath (None si la ruta no existe)."""
    return lambda path: jmespath.search(path, abstraction)


# ---------------------------------------------------------------- 2. claves y valores
def test_whole_abstraction(abstraction):
    """Compara todo: claves, valores, herencia, multiplicidades y roles no navegables ausentes."""
    assert abstraction == EXPECTED


def test_names_are_sorted(get):
    """El orden importa en el archivo, y la comparación de diccionarios no lo mira."""
    assert get("keys(classes)") == ["Booking", "Man", "Person", "Room"]
    assert get("keys(classes.Man.attributes)") == ["age", "check_in", "name"]
    assert get("keys(classes.Man.associations)") == ["bookings", "children", "parents", "spouse"]
    assert get("keys(classes.Person.attributes)") == ["check_in", "name"]
    assert get("keys(classes.Person.associations)") == ["bookings", "children", "parents", "spouse"]
    assert get("keys(classes.Booking.associations)") == ["booking_contact", "room"]


@pytest.mark.parametrize("name, getter", [
    ("check_in", "getCheck_in"),
    ("bookingContact", "getBookingContact"),
])
def test_getter_name(name, getter):
    assert function.getter_name(name) == getter


# ---------------------------------------------------------------- 3. línea de comandos
# tmp_path (carpeta temporal) y capsys (salida por pantalla) son fixtures de pytest
def test_writes_json_file(tmp_path):
    out = tmp_path / "out.json"
    assert main([MODEL, "-f", str(out)]) == 0
    assert json.loads(out.read_text(encoding="utf-8")) == EXPECTED


def test_stdout(capsys):
    assert main([MODEL, "-f", "-"]) == 0
    assert json.loads(capsys.readouterr().out) == EXPECTED


@pytest.mark.parametrize("file_name, content, message", [
    ("empty.py", "", "no define ningún DomainModel"),
    ("model.txt", "", "debe ser un archivo .py"),
    ("model.json", "{}", "debe ser un archivo .py"),
])
def test_invalid_model_is_an_error(tmp_path, capsys, file_name, content, message):
    path = tmp_path / file_name
    path.write_text(content, encoding="utf-8")
    assert main([str(path), "-f", "-"]) == 1
    assert message in capsys.readouterr().err
