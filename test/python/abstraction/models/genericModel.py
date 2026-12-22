"""Generic B-UML model for the abstraction function tests: it covers, in a small model, the cases the
abstraction function has to handle.

    Status: enumeration {ACTIVE, INACTIVE, ARCHIVED}

    ClassA(name: str, count: int, ratio: float, isEnabled: bool, createdAt: date, status: Status)
        describe(): str, increment(step: int)
    ClassB (abstract)(code: str, weight: float)
        compute(): float
    ClassC extends ClassB(dueTime: time, lastUpdate: datetime)
        reset(), rename(newName: str): bool

Associations ('->' = navigable only in that direction; '<->' = navigable both ways):

    ClassA.next      [0..1]  ->  ClassA (previous, not navigable)      A_Next       recursive
    ClassA.children  [*]     ->  ClassA (parent, not navigable)        A_Children   recursive
    ClassA.items     [2..3] <->  ClassB.owner    [1]                   A_Items
    ClassB.targets   [*]    <->  ClassC.sources  [1..*]                B_Targets
    ClassC.manager   [0..1]  ->  ClassA (managed, not navigable)       C_Manager

What it exercises: every primitive type and an enumeration as attribute types; getters of camelCase
names (getIsEnabled, not getIsenabled); multiplicities '0..1', '1', '2..3', '0..*' and '1..*'; two
recursive one-way associations; non-navigable ends (they must not appear); an abstract class;
attributes and roles inherited by ClassC from ClassB; and methods (they must not appear either).
"""
from besser.BUML.metamodel.structural import (
    BinaryAssociation, BooleanType, Class, DateTimeType, DateType, DomainModel, Enumeration,
    EnumerationLiteral, FloatType, Generalization, IntegerType, Method, Multiplicity, Parameter,
    Property, StringType, TimeType,
)

# ------------------------------------------------------------------------ enumeration
status = Enumeration("Status", literals={
    EnumerationLiteral("ACTIVE"),
    EnumerationLiteral("INACTIVE"),
    EnumerationLiteral("ARCHIVED"),
})

# ---------------------------------------------------------------------------- classes
class_a = Class("ClassA",
    attributes={
        Property("name", StringType),
        Property("count", IntegerType),
        Property("ratio", FloatType),
        Property("isEnabled", BooleanType),
        Property("createdAt", DateType),
        Property("status", status),
    },
    methods={
        Method("describe", type=StringType),
        Method("increment", parameters=[Parameter("step", IntegerType)]),
    })

class_b = Class("ClassB", is_abstract=True,
    attributes={
        Property("code", StringType),
        Property("weight", FloatType),
    },
    methods={
        Method("compute", type=FloatType),
    })

class_c = Class("ClassC",
    attributes={
        Property("dueTime", TimeType),
        Property("lastUpdate", DateTimeType),
    },
    methods={
        Method("reset"),
        Method("rename", parameters=[Parameter("newName", StringType)], type=BooleanType),
    })

c_extends_b = Generalization(general=class_b, specific=class_c)

# ----------------------------------------------------------------------- associations
a_next = BinaryAssociation("A_Next", {
    Property("next", class_a, multiplicity=Multiplicity(0, 1)),
    Property("previous", class_a, multiplicity=Multiplicity(0, "*"), is_navigable=False),
})

a_children = BinaryAssociation("A_Children", {
    Property("children", class_a, multiplicity=Multiplicity(0, "*")),
    Property("parent", class_a, multiplicity=Multiplicity(0, 1), is_navigable=False),
})

a_items = BinaryAssociation("A_Items", {
    Property("items", class_b, multiplicity=Multiplicity(2, 3)),
    Property("owner", class_a, multiplicity=Multiplicity(1, 1)),
})

b_targets = BinaryAssociation("B_Targets", {
    Property("targets", class_c, multiplicity=Multiplicity(0, "*")),
    Property("sources", class_b, multiplicity=Multiplicity(1, "*")),
})

c_manager = BinaryAssociation("C_Manager", {
    Property("manager", class_a, multiplicity=Multiplicity(0, 1)),
    Property("managed", class_c, multiplicity=Multiplicity(0, "*"), is_navigable=False),
})

generic_model = DomainModel(
    "GenericModel",
    types={status, class_a, class_b, class_c},
    associations={a_next, a_children, a_items, b_targets, c_manager},
    generalizations={c_extends_b},
)
