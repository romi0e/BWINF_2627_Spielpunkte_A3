import java.util.ArrayList;
import java.util.HashMap;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds = 3;
    int[] pointsPerRound = {1,2,3};
    int winPoints = 4;

    for (int round = 0; round < rounds; round++){
        ArrayList<int[]> bitArrays = intToBitArrays(round);

        for (int[] bitArray : bitArrays){

            Boolean[] playthrough = playthroughState(bitArray, rounds);

            int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);
            
            //dp pro durchlaufende Runde damit currentround = i

    
        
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
        for(int i = 0 ; i < (int)Math.pow(2,digits); i++){
            int num = i; 
            int[] bitArray = new int[digits];

            for(int j = 0; j < digits; j++){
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
            } else if(playthrough[i]){
                sumOfWonRounds += pointsPerRound[i];
            }
        }
        return sumOfWonRounds; 
    }

    private static ArrayList<HashMap<PlaythroughEnd, Integer>> pointsToWinDPtm(int sumOfWonRounds, int currentRoundIndex, int[] pointsPerRound,int winPoints){
        ArrayList<HashMap<PlaythroughEnd, Integer>> solution = new ArrayList<>();

        for (int i= currentRoundIndex; i < pointsPerRound.length ; i++){
            ArrayList<Integer> usedRounds = new ArrayList<>();

                if (sumOfWonRounds + pointsPerRound[currentRoundIndex+1] >= winPoints){
                    usedRounds.add(i);
                    solution.add(redundantRound(new PlaythroughEnd(overshot(pointsPerRound, usedRounds, winPoints), usedRounds), winPoints, pointsPerRound))
                    // redundant round ausrechnen und in eine 2. ArrayList, damit die indizes alignen
                } else {
                    int nextRoundPoints = pointsPerRound[i];
                    usedRounds.add(i);
                    int nextRoundIndex = currentRoundIndex+ 1;
                    pointsToWinDPtm(sumOfWonRounds + nextRoundPoints, nextRoundIndex, pointsPerRound, winPoints);
                    }
                }
            
        return solution; 
        }

    private static HashMap<PlaythroughEnd, Integer> redundantRound(PlaythroughEnd possibleSolution , int winPoints, int[] pointsPerRound){
        HashMap<PlaythroughEnd, Integer> redundantRoundPlaythrough = new HashMap<>();
    
            for (int j = 0; j < possibleSolution.usedRounds.size(); j++){
                if (possibleSolution.overshot <= pointsPerRound[possibleSolution.usedRounds.get(j)]){
                    redundantRoundPlaythrough.put(possibleSolution, possibleSolution.usedRounds.get(j));
                }
            }
        return redundantRoundPlaythrough;
    }
    
    private static int overshot(int[] pointsPerRound, ArrayList<Integer> usedRounds, int winPoints){
        int overshot=0;
        int sum=0; 
        for (int round : usedRounds){
            sum += pointsPerRound[usedRounds.get(round)];
        overshot = sum - winPoints;
        }
        return overshot; 
    }

}



