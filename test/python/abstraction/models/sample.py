"""Modelo chico que cubre lo que la función de abstracción distingue:

Status {open, closed}
abstract Person(name: str, check_in: str)      Man extends Person (age: int)
Person.parents [0..*] <-> Person.children [0..*]   is_child_of      (autoasociación, ambos navegables)
Person.spouse  [0..1] <-> Person.spouse_of [0..1]  is_coupled_with  (spouse_of no navegable)
Booking.booking_contact [1] <-> Person.bookings [0..*]  Booking_Person
Booking.room [1] <-> Room.reservations [2..5]  Booking_Room     (reservations no navegable)
"""
from besser.BUML.metamodel.structural import (
    BinaryAssociation, Class, DomainModel, Enumeration, EnumerationLiteral, Generalization, IntegerType,
    Multiplicity, Property, StringType, UNLIMITED_MAX_MULTIPLICITY,
)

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
sample_model = DomainModel("Sample", types={status, person, man, booking, room}, associations=associations,
                           generalizations={Generalization(general=person, specific=man)})
