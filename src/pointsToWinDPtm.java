import java.util.ArrayList;
import java.util.HashSet;

class PointsToWinDPtm {

    int sumOfWonRounds;
    int startRound;
    int winPoints;
    ArrayList<PlaythroughEnd> collectedPlaythroughEnds = new ArrayList<>();
    ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
    ArrayList<Integer> pointsPerRound = new ArrayList<>();
    HashSet<Integer> actuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal = new HashSet<>();
    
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

    private int overshoot(ArrayList<Integer> usedRounds) {
        int sum = sumOfWonRounds;

        for (int round : usedRounds){
            sum += pointsPerRound.get(round);
        }

        int overshoot = sum - winPoints;
        return overshoot;
    }

    public ArrayList<Integer> redundantRound(PlaythroughEnd playthroughEnd) {
        ArrayList<Integer> redundantRounds = new ArrayList<>();

        for (int j = 0; j < playthroughEnd.usedRounds.size(); j++) {
            if ( playthroughEnd.overshoot >= pointsPerRound.get(playthroughEnd.usedRounds.get(j))) {
                redundantRounds.add(playthroughEnd.usedRounds.get(j));
            }
        }

        return redundantRounds;
    }

    public Boolean compareRedundantRounds(ArrayList<PlaythroughEnd> playthroughEnds ) {
        Boolean redundantRoundExists = false;
        HashSet<Integer> neededUsedRounds = new HashSet<>();
        HashSet<Integer> redundantRounds = new HashSet<>();

        if (playthroughEnds.isEmpty()) {
            return false;
        }

        for (PlaythroughEnd i : playthroughEnds) {
            ArrayList<Integer> redundant = redundantRound(i);

            if (redundant.size() != 0) {
                redundantRoundExists = true;
                for (int round : redundant) {
                    redundantRounds.add(round);
                }
            } else {
                for (int round : i.usedRounds) {
                    neededUsedRounds.add(round);
                }
            }
        }
        
        if (!redundantRoundExists) {
            return false;
        }
        
        redundantRounds.removeAll(neededUsedRounds);
        if (!redundantRounds.isEmpty()) {
            actuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal.addAll(redundantRounds);
        } else {
            return false;
        }
        
        return true;
    }

    public void resetActuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal(HashSet<Integer> emptySet) {
        this.actuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal = emptySet;
    }
}
