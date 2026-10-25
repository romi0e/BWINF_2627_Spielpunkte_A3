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
                this.playthroughstate.add("not yet decided.");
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
        System.out.println("Current undecided round of playthrough: " + currentRound );
        System.out.println("Current state of the game:");
        for (int i = 0; i < playthroughstate.size(); i++) {
                System.out.println("Round " + i + " with " + pointsPerRound.get(i) + " point/s was " +  playthroughstate.get(i));
        }
        System.out.println("Winpoints can be reached by also winning: ");
        for (int i = 0; i < usedRounds.size(); i++) {
            System.out.println("Round " + usedRounds.get(i) + " with " + pointsPerRound.get(usedRounds.get(i)) + " point/s,");
        }
        System.out.println( "With this order of won rounds, round " + redundantRound + " was redundant for the actual win.");
        System.out.println(" ");
        System.out.println(" ");
    }
}
