# A3_Spielpunkte

## Project Description

A3_Spielpunkte is a contribution to the BWINF 2026/2027 round 1 task 3, with
corresponding name.

The project runs through a specified Array of points given in each consecutive round
of a gameshow and finds each possible state of the game where a round in the future
would not contribute to the given win of a specific chronological order of won round.

## Input Format

The input is a `.txt` file with information about the specific game with following
structure:

1. Line: Amount of rounds in the game.
2. Line: Amount of points of each round if won.
3. Line: Amount of points needed to win the game independent of current round.

## Output Format

The output from each possible playthroughstate is stored in an object of
the `outputlog` class and returned in terminal.

## References

1. [BWINF Task 3, 2026/2027](https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf)

## Authors

1. Jonathan Salomo [@apfelholz](https://github.com/apfelholz)
2. Ronja Johanna Ester [@romi0e](https://github.com/romi0e)
