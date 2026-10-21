import java.util.ArrayList;

public class PointsToWinDPtm {

    ArrayList<PlaythroughEnd> collectedPlaythroughEnds = new ArrayList<>();
    ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();
    int sumOfWonRounds;
    int startRound;
    int winPoints;

    public PointsToWinDPtm (int sumOfWonRounds, int startRound, int[] pointsPerRound, int winPoints) {
        this.sumOfWonRounds = sumOfWonRounds;
        this.startRound = startRound; 
        this.winPoints = winPoints;
        for (int i : pointsPerRound) {
            this.pointsPerRound.add(i);
        }
        
    }

    public ArrayList<PlaythroughEnd> DP (int currentRound, int reachedSum, ArrayList<Integer> usedRounds) {
        ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();

        if (currentRound >= pointsPerRound.size()) {
            return reachesWinPoints;
        }

        usedRounds.add(currentRound);
        
        if (reachedSum + pointsPerRound.get(currentRound) < winPoints) {
                reachesWinPoints.addAll(DP(currentRound + 1, reachedSum + pointsPerRound.get(currentRound), new ArrayList<>(usedRounds)));
        } else if (reachedSum + pointsPerRound.get(currentRound) >= winPoints) {
            if ( redundantRound(usedRounds, overshoot(usedRounds)) != -1) {
            reachesWinPoints.add(new PlaythroughEnd(redundantRound(usedRounds, overshoot(usedRounds)), new ArrayList<>(usedRounds)));
            }
        }
        usedRounds.remove(usedRounds.size()-1);
        reachesWinPoints.addAll(DP(currentRound + 1, reachedSum, new ArrayList<>(usedRounds)));
    
        return reachesWinPoints;
    }

    private int overshoot(ArrayList<Integer> usedRounds){
        int overshoot;
        int sum = sumOfWonRounds;
        for (int round : usedRounds){
            sum += pointsPerRound.get(round);
        }
        overshoot = sum - winPoints;
        return overshoot; 
    }

    // Problem : mehrere Runden können theoretisch Überflüssig sein, zb reaches win mit 1,2,3 mit overshoot 2, sowohl 1 als auch 2 können 
    // weggelassen werden um noch zu gewinnen:: Chronologität gewinnt? , die letzte Runde die das Kriterium erfüllt reicht ?? 

    public int redundantRound(ArrayList<Integer> usedRounds, int overshoot){
        
        int redundantRound = -1;
        for (int j = 0; j < usedRounds.size(); j++){
            // this can only happen once if the dp functions as should, except when rounds have the same Pointvalue !!
            if ( overshoot >= pointsPerRound.get(usedRounds.get(j))){
                redundantRound = usedRounds.get(j);
            }
        }
        return redundantRound;
    }

    public void addAllPlaythroughEnds (ArrayList<PlaythroughEnd> playthroughEnd) {
        for (PlaythroughEnd i : playthroughEnd) {
            collectedPlaythroughEnds.add(i);
        }
    }
    
}
