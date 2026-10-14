import java.util.ArrayList;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
    
    // Eingelesene Werte
    int rounds = 3;
    int[] pointsPerRound = {1,2,3};
    int winPoints = 4;

    for (int round = 0; round < rounds; round++){
        ArrayList<int[]> BitArrays = intToBitArrays(round);

        for (int[] bitArray : BitArrays){
            

            }

            int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);

            ArrayList<PlaythroughEnd> remainingPlaythroughs = pointsToWinDPtm(sumOfWonRounds, round, winPoints);


        }
    }

    
    
    // hier wird jetzt alles einmal pro Bit Array gemacht 

    for(int[] bitArray : BitArrays){
        
        
        
        // Aus Bool Array die restlichen Rundenpunkte als Arraylist für den Dp ausgeben (Das geht sicherlich cleaner)
        
        int[] remainingRounds = remainingRoundsPoints(playthrough, pointsPerRound);
        ArrayList<Integer> remainingDPtm = new ArrayList<>();
        for(int i : remainingRounds){
            remainingDPtm.add(i);
        }

        // existing sum für jeden Verlauf vorm DP: 

        

        // dp: 

        
        // Calculation of the redundand round with following connection with the round where it started of

        for(ArrayList<Integer> i : remainingPlaythroughs){
            int[] redundandRound = redundantRound(i, winPoints, sumOfWonRounds);
            
            for(int j : redundandRound){
                System.out.print(j);

            }
            System.out.println(" ");
        }
       
    }
 

    }

    private static Boolean[] playthroughs(int[] bitArray, int rounds){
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

    private static ArrayList<PlaythroughEnd> pointsToWinDPtm(int existingSum, ArrayList<Integer> remainingRounds, int winPoints){
        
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



}


