import java.util.ArrayList;

public class PointsToWinDPtm {

    ArrayList<Integer> usedRounds = new ArrayList<>();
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

    public ArrayList<PlaythroughEnd> DP (int currentRound, int newSumOfWonRounds, ArrayList<Integer> usedRounds) {
        ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();

        if (currentRound == pointsPerRound.size()-1) {
            return reachesWinPoints;
        }

        usedRounds.add(currentRound);
        if (newSumOfWonRounds + pointsPerRound.get(currentRound) < winPoints) {
            reachesWinPoints.addAll(DP(currentRound + 1, newSumOfWonRounds + pointsPerRound.get(currentRound), new ArrayList<>(usedRounds)));
        } else if (newSumOfWonRounds + pointsPerRound.get(currentRound) >= winPoints) {
            reachesWinPoints.add(new PlaythroughEnd(overshoot(usedRounds), new ArrayList<>(usedRounds)));
            usedRounds.remove(usedRounds.size()-1);
            reachesWinPoints.addAll(DP(currentRound + 1, newSumOfWonRounds, new ArrayList<>(usedRounds)));
        }
    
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

}
