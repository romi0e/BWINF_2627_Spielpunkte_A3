import java.util.ArrayList;

public class OutputLog {
    
    int currentRound;
    int redundantRound;
    int rounds;
    int winPoints;
    ArrayList<String> playthroughstate = new ArrayList<>();
    ArrayList<Integer> usedRounds = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();

    public OutputLog (int rounds, int[] pointsPerRound, int winPoints) {
        this.rounds = rounds;
        this.winPoints = winPoints;
        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
    }

    public OutputLog (int currentRound, Boolean[] playthroughstate, PlaythroughEnd playthroughEnd, int[] pointsPerRound, int redundantRound) {
        this.currentRound = currentRound;
        this.redundantRound = redundantRound;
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
        this.usedRounds = playthroughEnd.usedRounds;
    }

    public void printData() {
        System.out.println("Input Data:");
        System.out.println("Rounds: " + rounds);
        System.out.println("Points given in each round: ");
        System.out.print("{ " );
        for (int i : pointsPerRound) {
            System.out.print(i + " ");
        }
        System.out.print("}" );
        System.out.println("Points needed to win: " + winPoints);
        System.out.println();
        System.out.println( "Possible ways to play the game leading to rounds that dont influence the outcome for the given playthrough:");
    }

    public void printPlaythrough () {
        System.out.println("Current round: " + (currentRound + 1) );
        System.out.println("Current state of the game:");
        if (playthroughstate.size() == 0) {
                    System.out.println("No Rounds were played yet.");
                }
        for (int i = 0; i < playthroughstate.size(); i++) {
                System.out.println("Round " + (i + 1) + " (" + pointsPerRound.get(i) + " points): " +  playthroughstate.get(i));
        }
        System.out.println("Game can be won by also winning: ");
        for (int i = 0; i < usedRounds.size(); i++) {
            System.out.println("Round " + (usedRounds.get(i) + 1) + " (" + pointsPerRound.get(usedRounds.get(i)) + " points)");
        }
        System.out.println( "With this possible playthrough, round " + (redundantRound + 1) + " was redundant for the win.");
        System.out.println(" ");
    }

}
