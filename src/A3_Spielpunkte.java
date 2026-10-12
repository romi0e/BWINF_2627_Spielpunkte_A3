import java.util.ArrayList;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds; 
    int[] pointsPerRound = {2,3,5,6};
    int winPoints = 7;


    for(int i= 0; i <=  (int)Math.pow(2,pointsPerRound.length); i++){
        ArrayList<int[]> test = new ArrayList<>();
        test = intToBitArrays(pointsPerRound);
        for(int j= 0 ; j <= pointsPerRound.length - 1 ; j++ ){
            int[] tests = test.get(i);
            System.out.print(tests[j]);
        }
        System.out.println(" ");
    }
    

    }
      
    private static ArrayList<int[]> intToBitArrays(int[] pointsPerRound){
        ArrayList<int[]> allBitArrays = new ArrayList<>();
        for(int i = 0 ; i <= (int)Math.pow(2,pointsPerRound.length); i++){
            int num = i; 
            int[] inversePlaythrough = new int[pointsPerRound.length];

            for(int j = pointsPerRound.length - 1; j >= 0; j--){
                inversePlaythrough[j] = num % 2;
                num = num / 2; 
            }
            if( inversePlaythrough != null){
            allBitArrays.add(inversePlaythrough);
            }
        }
        return allBitArrays; 
        /* 
    }

    private static int sumOfPlayedRounds(Boolean[] playedRounds){

    }

    private static int[] remainingRounds(Boolean[] playedRounds){

    }

    private static int[] pointsToWinDPtm(int sum, ArrayList<Integer> roundsLeft, int winPoints){

    }

    private static int[] redundantRound(ArrayList<Integer> pointsToWin){

    }
*/
    }
}

