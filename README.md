# A3_Spielpunkte

## Project Description

A3_Spielpunkte is a contribution to the BWINF 2026/2027 round 1 task 3, with
corresponding name.

The project receives a List of points given in each consecutive round of a gameshow and finds each possible state of the game, where a round becomes redundant for the Future win. The respective round is redundant despite the fact that the outcome is still uncertain.

## How to run

The project is written in Java, only using standard Java libraries. Therefore a Java installation is needed.

To run the program, run:

`java -jar <program-file-path> <input-file-path>`

in Terminal

## Input Format

The input is a `.txt` file with information about the specific game with following structure:

1. Line: Amount of rounds in the game.
2. Line: Amount of points of each round if won.
3. Line: Amount of points needed to win the game independent of current round.

## Output Format

The output from each possible playthroughstate is stored in an object of the `outputlog` class and returned in terminal.

The following output prints out every state of the game, where a round has become completely redundant to reach the win sum. Rounds that have not been played yet are marked by `/`.

> current round  
> current state of game table:
> | round: | 1 | ... | n |
> | :-----: | :-----: | :-----: | :----: |
> | State: | won/lost | ... | / |

Additional information about the current state of the game:

> Sum of Points at this state of the game.

Every possible way to reach the win sum is shown in a table with following structure. Rounds that have already been played are marked by `//`, rounds that are lost in a possible way to win the game are marked by `/`. Won Rounds display the amount of points won. The last column displays either redundant rounds or none at all, marked by ˋ/ˋ.

> | round: | 1 | ... | n | redundant rounds |
> | :---: | :---: | :---: | :---: | :---: |
> | playthroughend 1: | points won/ no points | ... | points won/ no points | redundant rounds/ no round |
> | ... | | | | |

Following the table, the redundant round for this playthroughstate is displayed:

> round that is always redundant in this playthroughstate.

Additionally, the last line in terminal before the input data displays whether a round is always redundant independent of the way the game has played out until a certain point.

> Displays whether there exists a round that is redundant independent of playthroughstate.

The Last Lines print out the input Data, filename, runtime and amount of solutions for a given example file:

>Input Data: filename  
>Rounds:  
>Points given in each round:  
>points needed to win the game:  
>
>amount of Solutions:  
>runtime:

## References

1. [BWINF Task 3, 2026/2027](https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf)

## Authors

1. Jonathan Salomo [@apfelholz](https://github.com/apfelholz)
2. Ronja Johanna Ester [@romi0e](https://github.com/romi0e)
