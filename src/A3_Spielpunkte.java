import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {

    // mystisch herausfinden, wie man FilePaths übergibt: 

    //if (args == null || args.length == 0) {
    //    System.err.println("no passed filepath");
    //   return;
    //}

    //String filepath = args[0];

    String filepath = "C:\\Users\\arkro\\OneDrive\\Documents\\BWINF\\A3_Spielpunkte_2627\\A3_Spielpunkte_1\\Example_Files_BWINF\\punkte02.txt";
    String[] gameData = FileReader.AllLinesToString(filepath);
    
    // Eingelesene Werte in richtige Datenformate bringen
    
    int rounds = Integer.parseInt(gameData[0]);
    int[] pointsPerRound = new int[rounds];
    for (int i = 1; i <= rounds; i++) {
        pointsPerRound[i - 1] = Integer.parseInt(gameData[i]);
    }
    int winPoints = Integer.parseInt(gameData[gameData.length - 1]);

    // main program:

    Set<Integer> redundantRoundValues = new HashSet<>();
    ArrayList<PlaythroughEnd> redundantRoundPlaythroughEnds = new ArrayList<>();
    ArrayList<PlaythroughEnd> noRedundantPlaythroughEnds = new ArrayList<>();
    ArrayList<OutputLog> outputs = new ArrayList<>();
    for (int round = 0; round < rounds; round ++) {
        
        HashSet<int[]> bitArrays = intToBitArrays(round);
        for (int[] bitArray : bitArrays){
            Boolean[] playthrough = playthroughState(bitArray, rounds);
            int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);

            PointsToWinDPtm DP = new PointsToWinDPtm(sumOfWonRounds, round, pointsPerRound, winPoints);
            if (sumOfWonRounds >= winPoints) {
                continue;
            }
            ArrayList<PlaythroughEnd> reachesWinPointsThisRound = new ArrayList<>(DP.DP(round, sumOfWonRounds, new ArrayList<Integer>()));
            // addAllPlaythroughEnds(allPlaythroughEnds, reachesWinPointsThisRound);

            for (PlaythroughEnd j : reachesWinPointsThisRound) {
                if (DP.redundantRound(j) != -1 ) {
                    outputs.add(new OutputLog(round, playthrough, j, pointsPerRound, DP.redundantRound(j)));
                    redundantRoundValues.add(DP.redundantRound(j));
                    redundantRoundPlaythroughEnds.add(j);
                } else {
                    noRedundantPlaythroughEnds.add(j);
                }
            }

            // Ausgabe: ,, Hier werden duplikate ausgegeben

            for ( OutputLog output : outputs ) {
                output.printPlaythrough();
            }
        }
    }

    // 2. Teil
// 1. gibt es Runden ohne redundant rounds? Dann -> Nein
                // 2. sind alle Redundant Rounds die gleiche? -> Nein
                // 1 & 2: Kann ohne die Runde das spiel gewonnen werden (simplere Frage, reicht dann)
                
}

// spart noch keine duplicates 
private static HashSet<int[]> intToBitArrays(int digits){
        HashSet<int[]> BitArrays = new HashSet<>();
        
        if ( digits == 0) {
            BitArrays.add(new int[0]);
        }

        for (int i = 0; i < Math.pow(2, digits) ; i++){
            int num = i; 
            int[] bitArray = new int[digits];

            for (int j = 0; j < digits; j++){
                bitArray[j] = num % 2;
                num = (num + 1) / 2; 
                BitArrays.add(bitArray);
            }
            }
        return BitArrays;
    } 

    private static Boolean[] playthroughState(int[] bitArray, int rounds){
            Boolean[] playthrough = new Boolean[rounds];

            for (int i = 0; i < bitArray.length; i++) {
                if (bitArray[i] == 1) {
                    playthrough[i] = true;
                } else if (bitArray[i] == 0) {
                    playthrough[i] = false;
                }
            }
            
            for (int i = rounds - 1; i > bitArray.length - 1; i--) {
                playthrough[i] = null;
            }
         
        return playthrough; 
    }

    private static int sumOfWonRounds(Boolean[] playthrough, int[] pointsPerRound){
        int sumOfWonRounds = 0; 
        for (int i = 0; i < pointsPerRound.length; i++) {
            if (playthrough[i] == null || playthrough[i] == false) {
                continue;
            } else if (playthrough[i] == true) {
                sumOfWonRounds += pointsPerRound[i];
            }
        }
        return sumOfWonRounds; 
    }

    // for secondary task:

   public static int alwaysRedundant (ArrayList<PlaythroughEnd> noRedundantPlaythroughEnds, ArrayList<PlaythroughEnd> redundantRoundPlaythroughEnds, HashSet<Integer> redundantRoundValues) {
    int redundantRoundNotUsedElsewhere = -1;

    for (int i : redundantRoundValues) {
        for (int j = 0; j < noRedundantPlaythroughEnds.size(); j++) {
            for (int n = 0; n < noRedundantPlaythroughEnds.get(j).usedRounds.size(); n++) {
                if (i == noRedundantPlaythroughEnds.get(j).usedRounds.get(n)) {
                    redundantRoundNotUsedElsewhere = i;
                }
            }
        }
    }

     /*  if (allEqual(redundantRoundValues)) {

        for (int i = 0; i < noRedundantPlaythroughEnds.size(); i++) {
            for (int j = 0; j < noRedundantPlaythroughEnds.get(i).usedRounds.size(); j++) {
                if ( noRedundantPlaythroughEnds.get(i).usedRounds.get(j) == redundantRoundValues.get(i)) {
                    redundantRoundNotUsedElsewhere = redundantRoundValues.get(0);
                }
            }
        }
    } */
     return redundantRoundNotUsedElsewhere;
   }

   /* 
   public static Boolean allEqual (ArrayList<Integer> redundantRounds) {
        int allEqual = 0;
        for (int i = 0; i < redundantRounds.size() - 1; i++) {
            if (redundantRounds.get(i) != redundantRounds.get(i + 1)) {
                allEqual = -1; 
            }
        }
        if (allEqual == 0) {
            return true;
        } else {
            return false; 
        }
   }
  */ 
}



