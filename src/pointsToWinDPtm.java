import java.lang.reflect.Array;
import java.util.ArrayList;

class PointsToWinDPtm {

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

        reachesWinPoints.addAll(DP(currentRound + 1, reachedSum, new ArrayList<>(usedRounds)));
        usedRounds.add(currentRound);
        if (updateReachedSum(reachedSum, currentRound) < winPoints) {
                reachesWinPoints.addAll(DP(currentRound + 1, updateReachedSum(reachedSum, currentRound), new ArrayList<>(usedRounds)));
        } else if (updateReachedSum(reachedSum, currentRound) >= winPoints) {
            reachesWinPoints.add(new PlaythroughEnd(overshoot(usedRounds), new ArrayList<>(usedRounds)));
        }
        
        return reachesWinPoints;
    }

    private int updateReachedSum(int reachedSum, int currentRound) {
        int updatedReachedSum = reachedSum + pointsPerRound.get(currentRound); 

        return updatedReachedSum;
    }

    private int overshoot(ArrayList<Integer> usedRounds){
        int sum = sumOfWonRounds;

        for (int round : usedRounds){
            sum += pointsPerRound.get(round);
        }
        int overshoot = sum - winPoints;

        return overshoot;
    }

    public int redundantRound(PlaythroughEnd playthroughEnd){
        int redundantRound = -1;

        for (int j = 0; j < playthroughEnd.usedRounds.size(); j++){
            if ( playthroughEnd.overshoot >= pointsPerRound.get(playthroughEnd.usedRounds.get(j))){
                redundantRound = playthroughEnd.usedRounds.get(j);
            }
        }

        return redundantRound;
    }

    public Boolean compareRedundantRounds(ArrayList<PlaythroughEnd> playthroughEnds ) {
        Boolean sameRedundantRound = true; 
        
        if (playthroughEnds.size() == 0) {
            return false;
        }

        for (int i = 0; i < playthroughEnds.size() - 1; i++) {
            if (redundantRound(playthroughEnds.get(i)) == -1 || redundantRound(playthroughEnds.get(i)) != redundantRound(playthroughEnds.get(i+1))) {
                sameRedundantRound = false;
            } else {
                continue;
            }
        }

        return sameRedundantRound;
    }

}
