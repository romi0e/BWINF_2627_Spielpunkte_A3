import java.util.ArrayList;
import java.util.HashSet;

public class OutputLog {
    
    int currentRound;
    int rounds;
    int winPoints;
    int sumOfWonRounds;
    int redundantRound;
    HashSet<Integer> redundantRounds;
    ArrayList<String> playthroughstate = new ArrayList<>();
    ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();

    // constructor for input data
    public OutputLog (int rounds, int[] pointsPerRound, int winPoints) {
        this.rounds = rounds;
        this.winPoints = winPoints;

        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
    }

    // constructor for solution
    public OutputLog (int currentRound, int[] bitArray, ArrayList<PlaythroughEnd> reachesWinpoints, int[] pointsPerRound, HashSet<Integer> redundantRound, int sumOfWonRounds) {
        this.currentRound = currentRound;
        this.sumOfWonRounds = sumOfWonRounds;
        this.redundantRounds = new HashSet<>(redundantRound);
        this.reachesWinPoints = new ArrayList<>(reachesWinpoints);
        
        for (int i = 0; i < bitArray.length; i++) {
            if ( bitArray[i] == 1 ) {
                this.playthroughstate.add(" won");
            } else if ( bitArray[i] == 0 ) {
                this.playthroughstate.add("lost");
            }
        }

        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
    }

    public void printInputData(String filename) {

        System.out.println("Input Data from:  " + filename );
        System.out.println("Rounds:                        " + "| " + rounds);
        System.out.print("Points given in each round:    ");
        System.out.print("{ " );

        for (int i : pointsPerRound) {
            System.out.print(i + " ");
        }

        System.out.print("}" );
        System.out.println();
        System.out.println("Points needed to win:          | " + winPoints);
        System.out.println();
    }

    public void printPlaythrough () {

        System.out.println();
        System.out.println();

        System.out.println("New Playthrough:");
        System.out.println();
        System.out.println("Current unplayed round: |    " + (currentRound + 1) );
        System.out.println("Current state of the game:");

        if (currentRound == 0) {
            System.out.println("No Rounds were played yet.");
            System.out.println();
        } else {
            System.out.printf("%n");
            System.out.print("Round: | ");

            for (int i = 0; i < pointsPerRound.size(); i++) {
                System.out.printf("%3d   |  ", (i + 1));
            }

            System.out.println();
            System.out.print("-------+-------+");

            for (int i = 1; i < pointsPerRound.size(); i++) {
                System.out.printf("%3s", "--------+");
            }

            System.out.println();
            System.out.print("State: | ");

            for (int i = 0; i < pointsPerRound.size(); i++) {
                if (i < playthroughstate.size()) {
                    System.out.printf( "%3s  |  ", playthroughstate.get(i));
                } else {
                    System.out.printf( "%3s  |  ", " /  ");
                }
            }
            System.out.println();
            System.out.println();
            System.out.println("current points:         |    " + sumOfWonRounds);
        }

        System.out.println("Win can be achieved in following ways: ");
        System.out.printf("%n");
        System.out.print("Round:      | ");

        for (int i = 0; i < pointsPerRound.size(); i++) {
            System.out.printf("%3d   |  ", (i + 1));
        }
        System.out.printf("%3s|", "redundant round/s");

        System.out.println();
        System.out.print("            +");
        
        for (int i = 0; i < pointsPerRound.size(); i++) {
            System.out.printf("%3s", "-------+-");
        }

        System.out.printf("%3s", "------------------+");

        for (int playthroughEnd = 0; playthroughEnd < reachesWinPoints.size(); playthroughEnd++) {
            System.out.println();
            System.out.print("Won points: | ");

            for (int i = 0; i < pointsPerRound.size(); i++) {

                Boolean roundIncluded = false;
                for (int j : reachesWinPoints.get(playthroughEnd).usedRounds) {
                    if (j == i) {
                        roundIncluded = true;
                    }
                }   
                
                if (i < currentRound) {
                    System.out.printf( "%3s   |  ", "//");
                } else if (roundIncluded) {
                    System.out.printf( "%3d   |  ", pointsPerRound.get(i));
                } else {
                    System.out.printf( "%3s   |  ", " /");
                }
            }
        
        String redundantOutput = RedundantRoundToString(redundantRounds, reachesWinPoints.get(playthroughEnd).usedRounds);
        if ( !" ".equals(redundantOutput)) {
            System.out.printf("     %3s         |",  redundantOutput );
            
        } else {
            System.out.printf("     %3s         |", " /");
        }

        }

        System.out.println();
        System.out.println();
        System.out.print("Round/s { ");
        for (int redundant : redundantRounds) {
            System.out.print(redundant + 1 + " ");
        }
        System.out.print( "} is/are always redundant with this Playthroughstate and therefore unentertaining to watch.");

        System.out.println();
        System.out.println();
        System.out.println();
    
    }

    public String RedundantRoundToString( HashSet<Integer> redundantRounds, ArrayList<Integer> usedRounds) {
        StringBuilder SB = new StringBuilder();

        for (int redundant : redundantRounds) {
            for (int used : usedRounds) {
                if (redundant == used) {
                    SB.append(" ").append(redundant+1);
                }
            }
        }

        SB.append(" ");
        return SB.toString();
    }

    public void alwaysRedundant(Boolean alwaysRedundantRound, HashSet<Integer> redundantRound) {
        StringBuilder SB = new StringBuilder();

        for (int redundant : redundantRound){
            SB.append(redundant).append(" ");
        }

        if (alwaysRedundantRound) {
            System.out.println("Round/s { " + SB.toString() + "} is/are always redundant independent of the playthroughstate.");
        } else {
            System.out.println("No round is redundant independent from the playthroughstate.");
        }
    System.out.println();
    }

    public void printAmountOfSolutions(int outputSize) {
        System.out.println("Amount of Playthroughstates with redundant rounds:  " + outputSize);
    }

    public void printRuntime (long start, long end) {
        long runtime = (end - start)/(10000000);
        System.out.println("Runtime: " + runtime + "ms");
        System.out.println();
    }
}
