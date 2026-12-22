"""Tests de la función de abstracción (src/python/abstraction).

Necesitan BESSER importable: el python del entorno virtual de BESSER, o BESSER_HOME. Si no está, los
tests se omiten.

    $BESSER_HOME/venv/bin/python -m unittest discover -s test/python/abstraction -v   (desde la raíz)
"""
import contextlib
import io
import json
import os
import sys
import tempfile
import unittest

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))
sys.path.insert(0, os.path.join(ROOT, "src", "python"))

try:
    from besser.BUML.metamodel.structural import (
        BinaryAssociation, Class, DomainModel, Enumeration, EnumerationLiteral, Generalization, IntegerType,
        Multiplicity, Property, StringType, UNLIMITED_MAX_MULTIPLICITY,
    )
    from abstraction import function
    from abstraction.__main__ import main
    HAS_BESSER = True
except ImportError:
    HAS_BESSER = False

ATTRIBUTE_KEYS = {"type", "getter"}
ASSOCIATION_KEYS = {"type", "multiplicity", "getter", "opposite", "association", "inherited_from"}


def sample_model():
    """Modelo chico que cubre lo que la función de abstracción distingue:

    Status {open, closed}
    abstract Person(name: str, check_in: str)      Man extends Person (age: int)
    Person.parents [0..*] <-> Person.children [0..*]   is_child_of      (autoasociación, ambos navegables)
    Person.spouse  [0..1] <-> Person.spouse_of [0..1]  is_coupled_with  (spouse_of no navegable)
    Booking.booking_contact [1] <-> Person.bookings [0..*]  Booking_Person
    Booking.room [1] <-> Room.reservations [2..5]  Booking_Room     (reservations no navegable)
    """
    many = Multiplicity(0, UNLIMITED_MAX_MULTIPLICITY)
    status = Enumeration("Status", {EnumerationLiteral("open"), EnumerationLiteral("closed")})
    person = Class("Person", is_abstract=True,
                   attributes={Property("name", StringType, multiplicity=Multiplicity(0, UNLIMITED_MAX_MULTIPLICITY)),
                               Property("check_in", StringType)})
    man = Class("Man", attributes={Property("age", IntegerType)})
    booking = Class("Booking", attributes={Property("status", status)})
    room = Class("Room")
    associations = {
        BinaryAssociation("is_child_of", {Property("parents", person, multiplicity=many),
                                          Property("children", person, multiplicity=many)}),
        BinaryAssociation("is_coupled_with", {Property("spouse", person, multiplicity=Multiplicity(0, 1)),
                                              Property("spouse_of", person, multiplicity=Multiplicity(0, 1),
                                                       is_navigable=False)}),
        BinaryAssociation("Booking_Person", {Property("booking_contact", person, multiplicity=Multiplicity(1, 1)),
                                             Property("bookings", booking, multiplicity=many)}),
        BinaryAssociation("Booking_Room", {Property("room", room, multiplicity=Multiplicity(1, 1)),
                                           Property("reservations", booking, multiplicity=Multiplicity(2, 5),
                                                    is_navigable=False)}),
    }
    return DomainModel("Sample", types={status, person, man, booking, room}, associations=associations,
                       generalizations={Generalization(general=person, specific=man)})


def role(type_, multiplicity, getter, opposite, association, inherited_from=None):
    return {"type": type_, "multiplicity": multiplicity, "getter": getter, "opposite": opposite,
            "association": association, "inherited_from": inherited_from}


PERSON_ATTRIBUTES = {"check_in": {"type": "str", "getter": "getCheck_in"},
                     "name": {"type": "str", "getter": "getName"}}

EXPECTED = {
    "format": "besser-abstraction/2.0",
    "model": "Sample",
    "enumerations": {"Status": ["closed", "open"]},
    "classes": {
        "Booking": {
            "abstract": False,
            "extends": [],
            "attributes": {"status": {"type": "Status", "getter": "getStatus"}},
            "associations": {
                "booking_contact": role("Person", "1", "getBooking_contact", "bookings", "Booking_Person"),
                "room": role("Room", "1", "getRoom", "reservations", "Booking_Room"),
            },
        },
        "Man": {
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
        "Room": {"abstract": False, "extends": [], "attributes": {}, "associations": {}},
    },
}


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class AbstractionTest(unittest.TestCase):
    def setUp(self):
        self.data = function.abstraction(sample_model())

    def test_whole_abstraction(self):
        """El resultado completo de un modelo chico: si cambia algo del formato, este test lo muestra."""
        self.maxDiff = None
        self.assertEqual(self.data, EXPECTED)

    def test_every_key_is_always_present(self):
        """Atributos: solo type y getter (sin multiplicidad ni herencia). Roles: todas sus claves, siempre."""
        for name, cls in self.data["classes"].items():
            self.assertEqual(set(cls), {"abstract", "extends", "attributes", "associations"}, name)
            for attr, spec in cls["attributes"].items():
                self.assertEqual(set(spec), ATTRIBUTE_KEYS, f"{name}.{attr}")
            for rol, spec in cls["associations"].items():
                self.assertEqual(set(spec), ASSOCIATION_KEYS, f"{name}.{rol}")

    def test_inherited_attributes_and_roles(self):
        man = self.data["classes"]["Man"]
        self.assertEqual(man["attributes"]["name"], {"type": "str", "getter": "getName"})
        self.assertEqual(man["associations"]["parents"]["inherited_from"], "Person")
        self.assertIsNone(self.data["classes"]["Person"]["associations"]["parents"]["inherited_from"])

    def test_non_navigable_end_is_not_a_role(self):
        self.assertNotIn("spouse_of", self.data["classes"]["Person"]["associations"])
        self.assertEqual(self.data["classes"]["Room"]["associations"], {})

    def test_multiplicities(self):
        roles = self.data["classes"]["Man"]["associations"]
        self.assertEqual(roles["parents"]["multiplicity"], "0..*")
        self.assertEqual(roles["spouse"]["multiplicity"], "0..1")
        self.assertEqual(self.data["classes"]["Booking"]["associations"]["room"]["multiplicity"], "1")

    def test_names_are_sorted(self):
        self.assertEqual(list(self.data["classes"]), sorted(self.data["classes"]))
        for cls in self.data["classes"].values():
            self.assertEqual(list(cls["attributes"]), sorted(cls["attributes"]))
            self.assertEqual(list(cls["associations"]), sorted(cls["associations"]))

    def test_getter_name(self):
        self.assertEqual(function.getter_name("check_in"), "getCheck_in")
        self.assertEqual(function.getter_name("bookingContact"), "getBookingContact")


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class CommandLineTest(unittest.TestCase):
    def setUp(self):
        self.model = os.path.join(tempfile.mkdtemp(), "sample.py")
        with open(self.model, "w", encoding="utf-8") as f:
            f.write(f"import sys\nsys.path.insert(0, {os.path.dirname(os.path.abspath(__file__))!r})\n"
                    "from test_function import sample_model\nmodel = sample_model()\n")

    def test_writes_json_file(self):
        out = os.path.join(os.path.dirname(self.model), "out.json")
        with contextlib.redirect_stderr(io.StringIO()):
            self.assertEqual(main([self.model, "-f", out]), 0)
        with open(out, encoding="utf-8") as f:
            self.assertEqual(json.load(f), EXPECTED)

    def test_stdout(self):
        stdout = io.StringIO()
        with contextlib.redirect_stdout(stdout):
            self.assertEqual(main([self.model, "-f", "-"]), 0)
        self.assertEqual(json.loads(stdout.getvalue()), EXPECTED)

    def test_model_without_domain_model_is_an_error(self):
        empty = os.path.join(os.path.dirname(self.model), "empty.py")
        open(empty, "w").close()
        stderr = io.StringIO()
        with contextlib.redirect_stderr(stderr):
            self.assertEqual(main([empty, "-f", "-"]), 1)
        self.assertIn("no define ningún DomainModel", stderr.getvalue())

    def test_unsupported_file_is_an_error(self):
        stderr = io.StringIO()
        with contextlib.redirect_stderr(stderr):
            self.assertEqual(main(["model.txt", "-f", "-"]), 1)
        self.assertIn("no es un modelo BESSER", stderr.getvalue())

    def test_json_without_class_diagram_is_an_error(self):
        path = os.path.join(os.path.dirname(self.model), "empty.json")
        for data, message in (({"project": {"diagrams": {}}}, "no tiene diagramas de clases"),
                              ({}, "no es un proyecto ni un diagrama de clases")):
            with self.subTest(data=data):
                with open(path, "w", encoding="utf-8") as f:
                    json.dump(data, f)
                stderr = io.StringIO()
                with contextlib.redirect_stderr(stderr):
                    self.assertEqual(main([path, "-f", "-"]), 1)
                self.assertIn(message, stderr.getvalue())


if __name__ == "__main__":
    unittest.main()
