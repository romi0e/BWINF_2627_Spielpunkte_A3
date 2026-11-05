# A3_Spielpunkte

## Project Description

A3_Spielpunkte is a contribution to the BWINF 2026/2027 round 1 task 3, with
corresponding name.

The project runs through a specified Array of points given in each consecutive round
of a gameshow and finds each possible state of the game where a round in the future
would not contribute to the win of the game.

## Input Format

The input is a `.txt` file with information about the specific game with following
structure:

1. Line: Amount of rounds in the game.
2. Line: Amount of points of each round if won.
3. Line: Amount of points needed to win the game independent of current round.

## Output Format

The output from each possible playthroughstate is stored in an object of
the `outputlog` class and returned in terminal.

Outputlog first prints out the labeled input Data as follows:

>Input Data:  
>Rounds  
>Points given in each round  
>points needed to win the game

The following output prints out every state of the game, where a round has become completely redundant to reach
the win sum.

> current round  
> current state of game table:
> | round: | 1 | ... | n |
> | :-----: | :-----: | :-----: | :----: |
> | State: | won/lost | ... | won/lost |

Every possible way to reach the win sum is shown in a table with following structure

> | round: | n+1 | ... | last round | redunant round |
> | :---: | :---: | :---: | :---: | :---: |
> | playthroughend 1: | points won/ no points | ... | points won/ no points | redundant round/ no round |
> | ... | | | | |

Additionally, the last line in terminal displays whether a round is always redundant regardless of the
way the game has played out until a certain point.

> Displays whether there exists a round that is always redundant.

## References

1. [BWINF Task 3, 2026/2027](https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf)

## Authors

1. Jonathan Salomo [@apfelholz](https://github.com/apfelholz)
2. Ronja Johanna Ester [@romi0e](https://github.com/romi0e)
