import java.util.ArrayList;

public class OutputLog {
    
    int currentRound; 
    ArrayList<Boolean> playthroughstate; 
    ArrayList<Integer> usedRounds; 
    ArrayList<Integer> pointsPerRound;
    int redundantRound; 


    public OutputLog (int currentRound, Boolean[] playthroughstate, ArrayList<Integer> usedRounds, int redundantRound, int[] pointsPerRound) {
        this.currentRound = currentRound;
        this. redundantRound = redundantRound;
        for (int i = 0; i < playthroughstate.length; i++) {
            this.playthroughstate.add(playthroughstate[i]);
        }
        for (int i = 0; i < pointsPerRound.length; i++) {
            this.pointsPerRound.add(pointsPerRound[i]);
        }
        this.usedRounds = usedRounds;

    }

    public void printPlaythrough () {
        System.out.println("Current undecided round of playthrough: " + currentRound );
        System.out.println("Current state of the game:");
        for (int i = 0; i < playthroughstate.size(); i++) {
            if ( playthroughstate.get(i) == true ) {
                System.out.println("Round " + i + " was won with " + pointsPerRound.get(i) + " points.");
            } else {
                System.out.println("Round " + i + " was not won.");
            }
        }
        System.out.println("Winpoints can be reached by also winning round/s ");
        for (int i = 0; i < usedRounds.size(); i++) {
            System.out.println(usedRounds.get(i) + " with " + pointsPerRound.get(i) + " points,");
        }
        System.out.println( " with this order of won rounds, round " + redundantRound + " was redundant for the actual win.");
    }
}
