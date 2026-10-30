import java.util.ArrayList;
import java.util.HashSet;
import java.nio.file.Path;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {

    // mystisch herausfinden, wie man FilePaths übergibt: 

    //if (args == null || args.length == 0) {
    //    System.err.println("no passed filepath");
    //   return;
    //}

        //String filepath = args[0];

        String filepath = Path.of("Example_Files_BWINF", "punkte02.txt").toString();
        String[] inputData = FileReader.AllLinesToString(filepath);
    
        // sorting data into datastructures to work with
    
        int rounds = Integer.parseInt(inputData[0]);
        int[] pointsPerRound = new int[rounds];
        for (int i = 1; i <= rounds; i++) {
            pointsPerRound[i - 1] = Integer.parseInt(inputData[i]);
        }
        int winPoints = Integer.parseInt(inputData[inputData.length - 1]);

        OutputLog data = new OutputLog(rounds, pointsPerRound, winPoints);
        data.printStartData();

        // mainalgorithm

        ArrayList<Integer> allRedundantRounds = new ArrayList<>();
        HashSet<Integer> noRedundantRounds = new HashSet<>();

        for (int round = 0; round < rounds; round ++) {

            HashSet<int[]> bitArrays = intToBitArrays(round);

            for (int[] bitArray : bitArrays) {
                Boolean[] playthrough = playthroughState(bitArray, rounds);
                int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);

                ArrayList<OutputLog> outputs = new ArrayList<>();

                if (sumOfWonRounds < winPoints) {

                    PointsToWinDPtm DP = new PointsToWinDPtm(sumOfWonRounds, round, pointsPerRound, winPoints);
                    ArrayList<PlaythroughEnd> reachesWinPointsThisRound = new ArrayList<>(DP.DP(round, sumOfWonRounds, new ArrayList<Integer>()));
                
                    for (PlaythroughEnd i : reachesWinPointsThisRound) {    
                        if (DP.redundantRound(i) != -1) {
                            allRedundantRounds.add(DP.redundantRound(i));
                        }
                    }

                    if (DP.compareRedundantRounds(reachesWinPointsThisRound)) {
                        ArrayList<Integer> redundantRounds = new ArrayList<>();
                        for (PlaythroughEnd i : reachesWinPointsThisRound) {
                            redundantRounds.add(DP.redundantRound(i));
                        }
                        outputs.add(new OutputLog(round, playthrough, reachesWinPointsThisRound, pointsPerRound, redundantRounds));
                    }  
                    
                    HashSet<Integer> usedRounds = new HashSet<>(noRedundantRounds(reachesWinPointsThisRound, pointsPerRound));
                    for (int i : usedRounds) {
                        noRedundantRounds.add(i);
                    }

                }
                for ( int i = 0; i < outputs.size(); i++) {
                    outputs.get(i).printPlaythrough();
                }
            }
        }

        // 2. Task output: 

        if (equalRedundantRound(noRedundantRounds, allRedundantRounds)) {
            System.out.println("Round " + allRedundantRounds.get(0) + " is always redundant independent of the playthroughstate.");
        } else {
            System.out.println("No round is redundant independent from the playthroughstate.");
        }


    }
   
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
            
            for (int i = bitArray.length ; i < rounds; i++) {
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

    // lokal sammeln
    private static HashSet<Integer> noRedundantRounds (ArrayList<PlaythroughEnd> reachesWinPoints, int[] pointsPerRound) {
        PointsToWinDPtm DP = new PointsToWinDPtm(0, 0, pointsPerRound, 0);
        HashSet<Integer> usedRounds = new HashSet<>();

        for (PlaythroughEnd playthroughEnd : reachesWinPoints) {
            if (DP.redundantRound(playthroughEnd) == -1) {
                for (int i : playthroughEnd.usedRounds) {
                    usedRounds.add(i);
                }
            }
        }
        return usedRounds;
    }

    // global auf beide Tests angleichen
    private static Boolean equalRedundantRound (HashSet<Integer> allUsedRounds, ArrayList<Integer> allRedundantRounds) {    
        
        if (allRedundantRounds.size() == 0) { 
            return false;
        } else if (allRedundantRounds.size() == 1) {
        } else {
            for (int i = 0; i < allRedundantRounds.size() - 1; i++) {
                if (allRedundantRounds.get(i) != allRedundantRounds.get(i + 1)) {
                    return false;
                }
            }
        }
        for (int usedRound : allUsedRounds) {
            for (int redundantRound : allRedundantRounds) {
                if ( usedRound == redundantRound) {
                    return false;
                }
            }
        }
        return true;
    }

}


