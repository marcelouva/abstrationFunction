"""B-UML model for the abstraction function tests: a Team with its starting and substitute Players.

    Team(name: str, foundation_date: date, championships_won: int)
    Player(name: str, shirt_number: int, birth_date: date)

    Team.starters      [11]    <-> Player.starting_team   [0..1]   Team_Starters
    Team.substitutes   [5..8]  <-> Player.substitute_team [0..1]   Team_Substitutes
"""
from besser.BUML.metamodel.structural import (
    BinaryAssociation, Class, DateType, DomainModel, IntegerType, Multiplicity, Property, StringType,
)

team = Class("Team", attributes={
    Property("name", StringType),
    Property("foundation_date", DateType),
    Property("championships_won", IntegerType),
})

player = Class("Player", attributes={
    Property("name", StringType),
    Property("shirt_number", IntegerType),
    Property("birth_date", DateType),
})

starters = BinaryAssociation("Team_Starters", {
    Property("starters", player, multiplicity=Multiplicity(11, 11)),
    Property("starting_team", team, multiplicity=Multiplicity(0, 1)),
})

substitutes = BinaryAssociation("Team_Substitutes", {
    Property("substitutes", player, multiplicity=Multiplicity(5, 8)),
    Property("substitute_team", team, multiplicity=Multiplicity(0, 1)),
})

team_player_model = DomainModel("TeamPlayer", types={team, player}, associations={starters, substitutes})
