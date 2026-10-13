import java.util.ArrayList;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds = 3;
    int[] pointsPerRound = {1,2,3};
    int winPoints = 4;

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
        
        // Aus Bool Array die restlichen Rundenpunkte als Arraylist für den Dp ausgeben (Das geht sicherlich cleaner)
        
        int[] remainingRounds = remainingRoundsPoints(playthrough, pointsPerRound);
        ArrayList<Integer> remainingDPtm = new ArrayList<>();
        for(int i : remainingRounds){
            remainingDPtm.add(i);
        }

        // existing sum für jeden Verlauf vorm DP: 

        int achievedSum = sumOfPlayedRounds(playthrough, pointsPerRound);

        // dp: 

        ArrayList<ArrayList<Integer>> remainingPlaythroughs = new ArrayList<>(pointsToWinDPtm(achievedSum, remainingDPtm, winPoints));

        // Calculation of the redundand round with following connection with the round where it started of

        for(ArrayList<Integer> i : remainingPlaythroughs){
            int[] redundandRound = redundantRound(i, winPoints, achievedSum);
            
            for(int j : redundandRound){
                System.out.print(j);

            }
            System.out.println(" ");
        }
       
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
            if(playedRounds[i] == null){
                continue;
            } else if(playedRounds[i]){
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

    private static ArrayList<ArrayList<Integer>> pointsToWinDPtm(int existingSum, ArrayList<Integer> remainingRounds, int winPoints){
        
        ArrayList<ArrayList<Integer>> solution = new ArrayList<>();

        for(int i=0 ; i < remainingRounds.size() ; i++){
             ArrayList<Integer> pointsToWin = new ArrayList<>();

            for(int k=0 ; k < remainingRounds.size(); k++){
                pointsToWin.add(0);
            }

                if(remainingRounds.get(i) == 0){
                    continue; 
                } else if(existingSum + remainingRounds.get(i) >= winPoints){
                    pointsToWin.set(i, remainingRounds.get(i));
                    solution.add(new ArrayList<Integer>(pointsToWin));
                } else {
                    int hilfe = remainingRounds.get(i);
                    ArrayList<Integer> leftover = new ArrayList<>(remainingRounds);
                    for(int k= 0; k<=i ; k++){
                        leftover.set(k,0);
                    }
                    for(ArrayList<Integer> sub : pointsToWinDPtm(existingSum + hilfe, leftover, winPoints)){
                        sub.set(i,hilfe);
                        solution.add(sub);
                    }
                }
        }
        return solution; 
    }

    // gibt int[] mit der Runde die für den Verlauf unnötig war

    private static int[] redundantRound(ArrayList<Integer> pointsToWin, int winPoints, int achievedSum){
        int rest; 
        int sum = achievedSum; 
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



}


