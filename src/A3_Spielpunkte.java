import java.util.ArrayList;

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
            //ArrayList<PlaythroughEnd> remainingPlaythroughs = pointsToWinDPtm(sumOfWonRounds, round, winPoints);

    
        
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


    private static ArrayList<PlaythroughEnd> pointsToWinDPtm(int sumOfWonRounds, Boolean[] playthrough, int[] pointsPerRound,int winPoints){
        ArrayList<PlaythroughEnd> solution = new ArrayList<>();

        for (int i=0 ; i < pointsPerRound.length ; i++){
            ArrayList roundsUsed = new ArrayList<>();
            ArrayList roundsToWin = new ArrayList<>();
            

                if (playthrough[i] != null && playthrough[i] == true){
                    roundsUsed.add(i);
                } else if (playthrough[i] != null && playthrough[i] == false){
                    continue;
                } else if (sumOfWonRounds + pointsPerRound[i] >= winPoints){
                    roundsToWin.add(i);
                    roundsUsed.add(i);
                    solution.add(new PlaythroughEnd(overshot(pointsPerRound, roundsToWin, winPoints), roundsUsed));

                    // redundant round ausrechnen und in eine 2. ArrayList, damit die indizes alignen
                } else {




                    int hilfe = pointsPerRound[i];
                    ArrayList<Integer> leftover = new ArrayList<>(remainingRounds);
                    for(int k= 0; k<=i ; k++){
                        leftover.set(k,0);
                    }
                    for(ArrayList<Integer> sub : pointsToWinDPtm(sumOfWonRounds + hilfe, leftover, winPoints)){
                        sub.set(i,hilfe);
                        solution.add(sub);
                    }
                }
        }
        return solution; 
    }


    private static int[] redundantRound(ArrayList<Integer> pointsToWin, int winPoints, int sumWonRounds){
        int rest; 
        int sum = sumWonRounds; 
        int[] redundantRound = new int[pointsToWin.size()];

        for(int i=0; i< pointsToWin.size(); i++){
            sum+=pointsToWin.get(i);
        }

        rest = sum - winPoints;
        for(int i= 0 ; i < pointsToWin.size() ; i++){
            if(pointsToWin.get(i) <= rest ){
                redundantRound[i] = pointsToWin.get(i);
            } else {
                redundantRound[i]=0;
            }
        } 
        return redundantRound;
    }

    private static int overshot(int[] pointsPerRound, ArrayList<Integer> roundsToWin, int winPoints){
        int overshot;
        int sum=0; 
        for (int round : roundsToWin){
            sum += pointsPerRound[round];
        }
        overshot = sum - winPoints;
        return overshot; 
    }


}


