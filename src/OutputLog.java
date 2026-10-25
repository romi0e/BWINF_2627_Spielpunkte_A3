import java.util.ArrayList;

public class OutputLog {
    
    int currentRound;
    ArrayList<String> playthroughstate = new ArrayList<>();
    ArrayList<Integer> usedRounds = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();
    int redundantRound;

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
