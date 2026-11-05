import java.util.ArrayList;

public class OutputLog {
    
    int currentRound;
    int rounds;
    int winPoints;
    int redundantRound = -1;
    int sumOfWonRounds;
    ArrayList<Integer> redundantRounds;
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
    public OutputLog (int currentRound, int[] bitArray, ArrayList<PlaythroughEnd> playthroughEnd, int[] pointsPerRound, ArrayList<Integer> redundantRound, int sumOfWonRounds) {
        this.currentRound = currentRound;
        this.redundantRounds = new ArrayList<>(redundantRound);
        this.sumOfWonRounds = sumOfWonRounds;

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

        for (int i = 0; i < playthroughEnd.size(); i++) {
            this.reachesWinPoints.add(playthroughEnd.get(i));
        }
    }

    public void printInputData() {

        System.out.println("Input Data:");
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
        System.out.println( "Playthroughs where a round becomes redundant before the game is won:");
        System.out.println();
    }

    public void printPlaythrough () {

        System.out.println("New Playthrough:");
        System.out.println();
        System.out.println("Current unplayed round: |    " + (currentRound + 1) );
        System.out.println("Current state of the game:");

        if (currentRound == 0) {
            System.out.println("No Rounds were played yet.");
        } else {
            System.out.printf("%n");
            System.out.print("Round: | ");
            for (int i = 0; i < pointsPerRound.size(); i++) {
                System.out.printf("%3d   |  ", (i + 1));
            }
            System.out.println();
            System.out.print("State: | ");
            for (int i = 0; i < playthroughstate.size(); i++) {
                System.out.printf( "%3s  |  ", playthroughstate.get(i));
            }
            System.out.println();
            System.out.println();
            System.out.println("current won points:     |    " + sumOfWonRounds);
            
            
            
        }



        System.out.println();
    }

    public void printPlaythroughold () {

        System.out.println("With this state, the game can be won in following ways: ");
        System.out.println();

        for (int i = 0; i < reachesWinPoints.size(); i++) {
            int currentRedundantRound = redundantRounds.get(i);
            System.out.println("Possible order of won rounds that reach winpoints: ");

            for (int j = 0; j < reachesWinPoints.get(i).usedRounds.size(); j++) {
                System.out.println( "Round " + (reachesWinPoints.get(i).usedRounds.get(j) + 1) + " with " + pointsPerRound.get(reachesWinPoints.get(i).usedRounds.get(j)) + " Points" );
            }

            if (currentRedundantRound != -1) {
                System.out.println("In this playthroughend, round " + (currentRedundantRound + 1) + " was redundant");
                redundantRound = currentRedundantRound;
            } else {
                System.out.println("In this playthroughend, no round was redundant");
            }
            System.out.println();
        }

        System.out.println("With this state of the game " + (redundantRound + 1) + " is redundant in every combination of rounds that can still win the game while including round " + (redundantRound + 1));
        System.out.println();
        System.out.println();
    }   

    public void equalRoundCheck(Boolean equalRedundantRound, int redundantRound) {
        
         if (equalRedundantRound) {
            System.out.println("Round " + (redundantRound + 1) + " is always redundant independent of the playthroughstate.");
        } else {
            System.out.println("No round is redundant independent from the playthroughstate.");
        }
    }

    public void amountOfSolutions(int outputSize) {
        // Problem: Solution wird jeweils lokal ausgegeben, also gibt es nie eine komplette array list ?? 
    }
}
