Part 1. Comparison Table

Criteria       | Inheritance      | Composition       | Aggregation
---------------|------------------|-------------------|------------------
Relationship   | Is-a             | Owns / Part-of    | Has-a / Uses
Description    | Class inherits   | Object owns       | Object uses
               | another class    | another object    | another object
Dependency     | Subclass depends | Part depends      | Objects can exist
               | on superclass    | on the whole      | independently
Implementation | extends          | Object created    | Object passed
               |                  | inside a class    | from outside
Example        | Goalkeeper is    | Match owns        | Team has
               | a Player         | its Score         | a Player