import java.util.ArrayList;

public class OutputLog {
    
    int currentRound;
    int rounds;
    int winPoints;
    int redundantRound = -1;
    ArrayList<Integer> redundantRounds;
    ArrayList<String> playthroughstate = new ArrayList<>();
    ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();

    public OutputLog (int rounds, int[] pointsPerRound, int winPoints) {
        this.rounds = rounds;
        this.winPoints = winPoints;
        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
    }

    public OutputLog (int currentRound, Boolean[] playthroughstate, ArrayList<PlaythroughEnd> playthroughEnd, int[] pointsPerRound, ArrayList<Integer> redundantRound) {
        this.currentRound = currentRound;
        this.redundantRounds = new ArrayList<>(redundantRound);
        for (int i = 0; i < playthroughstate.length; i++) {
            if ( playthroughstate[i] == null ) {
                continue;
            } else if ( playthroughstate[i] == true ) {
                this.playthroughstate.add("won.");
            } else if ( playthroughstate[i] == false ) {
                this.playthroughstate.add("lost.");
            }
        }
        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
        for (int i = 0; i < playthroughEnd.size(); i++) {
            this.reachesWinPoints.add(playthroughEnd.get(i));
        }
        
    }


    public void printStartData() {
        System.out.println("Input Data:");
        System.out.println("Rounds: " + rounds);
        System.out.println("Points given in each round: ");
        System.out.print("{ " );
        for (int i : pointsPerRound) {
            System.out.print(i + " ");
        }
        System.out.print("}" );
        System.out.println();
        System.out.println("Points needed to win: " + winPoints);
        System.out.println();
        System.out.println( "Playthroughs where a round becomes redundant for every possible way to win:");
        System.out.println();
    }

    public void printPlaythrough () {
        System.out.println(" ");
        System.out.println("Current unplayed round: " + (currentRound + 1) );
        System.out.println();
        System.out.println("Current state of the game:");
        if (playthroughstate.size() == 0) {
                    System.out.println("No Rounds were played yet.");
                }
        for (int i = 0; i < playthroughstate.size(); i++) {
                System.out.println("Round " + (i + 1) + " with " + pointsPerRound.get(i) + " points was " +  playthroughstate.get(i));
        }
        System.out.println();
        System.out.println("At this point of the game it's possible to win the game with these combinations of won rounds: ");
        System.out.println(" ");
        
        int currentRedundantRound = -1;
        for (int i = 0; i < reachesWinPoints.size(); i++) {
            currentRedundantRound = redundantRounds.get(i);
            System.out.println("Combination of rounds that can be won to win the game: ");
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
        System.out.println();
        System.out.println("Since round " + (redundantRound + 1) + " was redundant in every possibility to still win the game, it's always unentertaining to watch.");
        System.out.println();
        System.out.println();
    }   

    public int getRedundantRound () {
        return redundantRound;
    }

}
