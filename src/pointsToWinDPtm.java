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

    public ArrayList<PlaythroughEnd> pointsToWinDPtm (int startRound, int newSumOfWonRounds, ArrayList<Integer> usedRounds) {
        ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();

        pointsToWinDPtm(startRound + 1, sumOfWonRounds, usedRounds);

        if (newSumOfWonRounds >= winPoints) {
            reachesWinPoints.add(new PlaythroughEnd(overshoot(), usedRounds));
        }





        return reachesWinPoints;
    }

    private static int overshoot(int[] pointsPerRound, ArrayList<Integer> usedRounds, int winPoints, int sumOfWonRounds){
        int overshoot;
        int sum = sumOfWonRounds;
        for (int round : usedRounds){
            sum += pointsPerRound[round];
        }
        overshoot = sum - winPoints;
        return overshoot; 
    }



    /*
    public ArrayList<PlaythroughEnd> DPtm () {

        if(round >= pointsPerRound.length){
            return reachesWinPoints;
        }
        // schatzie soll eigentlich alle kombinationen vom geradigen stand aus zu WinPoints zu kommen ausgeben, tut schatzie aber nicht 
        if (sumOfWonRounds + pointsPerRound[round] >= winPoints) {
            usedRounds.add(round);
            reachesWinPoints.add(new PlaythroughEnd(overshoot(pointsPerRound, new ArrayList<>(usedRounds) , winPoints, staticSumOfWonRounds), new ArrayList<>(usedRounds)));
            usedRounds.remove(usedRounds.size()-1);
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds, staticSumOfWonRounds, round + 1, new ArrayList<>(usedRounds) , pointsPerRound, winPoints));
        } else {
            // diese Runde überspringen und einmal behalten
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds, staticSumOfWonRounds, round + 1, new ArrayList<>(usedRounds), pointsPerRound, winPoints));
            usedRounds.add(round);
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds + pointsPerRound[round], staticSumOfWonRounds, round + 1, new ArrayList<>(usedRounds), pointsPerRound, winPoints));
        }
        return reachesWinPoints; 
    }
    

        return null;
    }
    */

}
