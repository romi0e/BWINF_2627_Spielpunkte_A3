import java.util.ArrayList;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds; 
    int[] pointsPerRound = {2,3,5,6};
    int winPoints = 7;

    ArrayList<int[]> allBitArrays = new ArrayList<>(); 
    allBitArrays = intToBitArrays(pointsPerRound); 
    
    // hier wird jetzt alles einmal pro Bit Array gemacht 

    for(int[] bitArray : allBitArrays){
        Boolean firstOne = false; 
        Boolean[] playthrough = new Boolean[pointsPerRound.length]; 

        for(int i= pointsPerRound.length-1; i >= 0; i--){
            if(bitArray[i] == 1){
                firstOne = true; 
            }
            if(bitArray[i] == 1 && firstOne == true){
                playthrough[i]= true;  
            } else if (bitArray[i] == 0 && firstOne == true){
                playthrough[i]= false;
            } else {
                playthrough[i]= null;
            }

        }
        if(!firstOne){
            continue; 
        }
       
        // hier geht es weiter 

    }
 

    }
      
    private static ArrayList<int[]> intToBitArrays(int[] pointsPerRound){
        ArrayList<int[]> allBitArrays = new ArrayList<>();
        for(int i = 0 ; i < (int)Math.pow(2,pointsPerRound.length); i++){
            int num = i; 
            int[] inversePlaythrough = new int[pointsPerRound.length];

            for(int j = 0; j < pointsPerRound.length; j++){
                inversePlaythrough[pointsPerRound.length-1-j] = num % 2;
                num = num / 2; 
            }
            allBitArrays.add(inversePlaythrough);
            }
        return allBitArrays;
    } 
    

    private static int sumOfPlayedRounds(Boolean[] playedRounds, int[] pointsPerRound){
        int sumOfPlayedRounds=0; 
        for(int i= 0 ; i<pointsPerRound.length ; i++ ){
            if(playedRounds[i]){
                sumOfPlayedRounds += pointsPerRound[i];
            }
        }
        return sumOfPlayedRounds; 
    }

    private static int[] remainingRoundsPoints(Boolean[] playedRounds, int[] pointsPerRound){
        int[] remainingRoundsPoints = new int[pointsPerRound.length];
        for(int i=0 ; i < pointsPerRound.length ; i++ ){
            if(playedRounds[i] == null){
                remainingRoundsPoints[i] = pointsPerRound[i];
            } else {
                remainingRoundsPoints[i] = 0; 
            }
        }
        return remainingRoundsPoints; 
    }

    private static int[] pointsToWinDPtm(int sum, ArrayList<Integer> roundsLeft, int winPoints){

        return null; 
    }

    // muss in main noch in ein int[] hinzugefügt werden ? , ?? 

    private static int[] redundantRound(int[] pointsToWin, int winPoints){
        int rest; 
        int sum = 0; 
       


        rest = sum - winPoints; 
        return null; 
    }



}


