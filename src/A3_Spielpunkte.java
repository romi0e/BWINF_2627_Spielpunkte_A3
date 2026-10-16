import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds = 3;
    int[] pointsPerRound = {1,2,3};
    int winPoints = 4;


    ArrayList<ArrayList<PlaythroughEnd>> reachesWinPoints = new ArrayList<>();
    for (int round = 0; round < rounds; round++){
        ArrayList<int[]> bitArrays = intToBitArrays(round);

        for (int[] bitArray : bitArrays){
            Boolean[] playthrough = playthroughState(bitArray, rounds);
            int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);
            

            
            reachesWinPoints.add(pointsToWinDPtm(sumOfWonRounds, round, pointsPerRound, winPoints)); 
            
            for(ArrayList<PlaythroughEnd> i : reachesWinPoints){
                for (PlaythroughEnd j : i) {
                    int redundantRound = redundantRound(j, winPoints, pointsPerRound);
                    int unWonRound = round-1;

                    System.out.println("possible Playthrough including redundant rounds:");
                    System.out.println("current  Round out of " + rounds + ": " + unWonRound);
                    System.out.println("If Rounds: ");
                    for (int n : j.usedRounds) {
                        System.out.print(n + " ");
                    }
                    System.out.println(" ");
                    System.out.println("are won, Round " + redundantRound + " is redundant for the win.");
                    System.out.println();
                }
            }

            
        }
        
        

       

    }

    


}

    private static Boolean[] playthroughState(int[] bitArray, int rounds){
            Boolean[] playthrough = new Boolean[rounds];

            for (int i = 0; i > bitArray.length; i++){
                if (bitArray[i] == 1){
                    playthrough[i] = true;
                } else if (bitArray[i] == 0){
                    playthrough[i] = false;
                }
            }
            for (int i = bitArray.length-1; i > rounds; i++){
                playthrough[i] = null;
            }    
        return playthrough; 
    }
      
    private static ArrayList<int[]> intToBitArrays(int digits){
        ArrayList<int[]> BitArrays = new ArrayList<>();
        for (int i = 0; i < (int)Math.pow(2,digits); i++){
            int num = i; 
            int[] bitArray = new int[digits];

            for (int j = 0; j < digits; j++){
                bitArray[j] = num % 2;
                num = num / 2; 
            }
            BitArrays.add(bitArray);
            }
        return BitArrays;
    } 

    private static int sumOfWonRounds(Boolean[] playthrough, int[] pointsPerRound){
        int sumOfWonRounds = 0; 
        for (int i = 0; i < pointsPerRound.length; i++){
            if (playthrough[i] == null){
                continue;
            } else if (playthrough[i]){
                sumOfWonRounds += pointsPerRound[i];
            }
        }
        return sumOfWonRounds; 
    }

    private static ArrayList<PlaythroughEnd> pointsToWinDPtm(int sumOfWonRounds, int round, int[] pointsPerRound,int winPoints){
        ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
        // for (int i = rounds; i < pointsPerRound.length; i++){
            ArrayList<Integer> usedRounds = new ArrayList<>();
                if (sumOfWonRounds + pointsPerRound[round] >= winPoints){
                    usedRounds.add(round);
                    reachesWinPoints.add(new PlaythroughEnd(overshot(pointsPerRound, usedRounds, winPoints), usedRounds));
                    if (round < pointsPerRound.length - 1){
                    reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds + pointsPerRound[round], round + 1, pointsPerRound, winPoints));
                    }
                } else {
                    usedRounds.add(round);
                    if (round < pointsPerRound.length - 1){
                    reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds + pointsPerRound[round], round + 1, pointsPerRound, winPoints));
                    }
                }
                // }
            
        return reachesWinPoints; 
    }

    private static int redundantRound(PlaythroughEnd reachesWinPoints, int winPoints, int[] pointsPerRound){
        
        int redundantRound = 0;
        for (int j = 0; j < reachesWinPoints.usedRounds.size(); j++){
            if (reachesWinPoints.overshot <= pointsPerRound[reachesWinPoints.usedRounds.get(j)]){
                redundantRound = reachesWinPoints.usedRounds.get(j);
            }
        }
        if (redundantRound == 0) {
            return 0;
        } else {
            return redundantRound;
        } 
    }
    

    private static int overshot(int[] pointsPerRound, ArrayList<Integer> usedRounds, int winPoints){
        int overshot = 0;
        int sum = 0; 
        for (int round : usedRounds){
            sum += pointsPerRound[round];
            overshot = sum - winPoints;
        }
        return overshot; 
    }

}



