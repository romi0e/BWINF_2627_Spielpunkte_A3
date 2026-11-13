import java.io.PrintStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();


    //if (args == null || args.length == 0) {
    //    System.err.println("no passed filepath");
    //   return;
    //}

    //String filepath = args[0];

        String filepath = Path.of("Example_Files_BWINF", "Punkte05.txt").toString();
        String[] inputData = FileReader.AllLinesToString(filepath);

        System.setOut(new PrintStream(Path.of("Dokumentation","Punkte05_Solutions").toString()));
    
        // sorting data into datastructures to work with
        int rounds = Integer.parseInt(inputData[0]);
        int winPoints = Integer.parseInt(inputData[inputData.length - 1]);

        int[] pointsPerRound = new int[rounds];
        for (int i = 1; i <= rounds; i++) {
            pointsPerRound[i - 1] = Integer.parseInt(inputData[i]);
        }

        OutputLog data = new OutputLog(rounds, pointsPerRound, winPoints);

        // main algorithm
        Boolean noRedundantRounds = true;
        int AmountOfSolutions = 0;
        ArrayList<Integer> allRedundantRounds = new ArrayList<>();
        HashSet<Integer> usefulRounds = new HashSet<>();

        for (int round = 0; round < rounds; round ++) {

            ArrayList<int[]> bitArrays = intToBitArrays(round);
            for (int[] bitArray : bitArrays) {
                int sumOfWonRounds = sumOfWonRounds(bitArray, pointsPerRound);

                ArrayList<OutputLog> outputs = new ArrayList<>();
                if (sumOfWonRounds < winPoints) {
                    PointsToWinDPtm DP = new PointsToWinDPtm(sumOfWonRounds, round, pointsPerRound, winPoints);
                    
                    ArrayList<PlaythroughEnd> reachesWinPointsThisRound = new ArrayList<>(DP.DP(round, sumOfWonRounds, new ArrayList<Integer>()));

                    if (DP.compareRedundantRounds(reachesWinPointsThisRound)) {
                        ArrayList<Integer> redundantRounds = new ArrayList<>();

                        for (PlaythroughEnd i : reachesWinPointsThisRound) {
                            int redundantRound = DP.redundantRound(i);
                            redundantRounds.add(redundantRound);

                            if (redundantRound != -1) {
                                allRedundantRounds.add(redundantRound);
                            }
                        }

                        outputs.add(new OutputLog(round, bitArray, reachesWinPointsThisRound, pointsPerRound, redundantRounds, sumOfWonRounds));
                    }  
                    
                    HashSet<Integer> usedRounds = new HashSet<>(neededUsedRounds(reachesWinPointsThisRound, pointsPerRound));
                    for (int i : usedRounds) {
                        usefulRounds.add(i);
                    }
                }

                if (outputs.size() != 0) {
                    noRedundantRounds = false;
                }
                
                for ( int i = 0; i < outputs.size(); i++) {
                    outputs.get(i).printPlaythrough();
                    AmountOfSolutions += 1;
                }
            }
        }

        if (noRedundantRounds) {
            System.out.println("There exists no combination of won rounds, where a round becomes redundant for the win");
        }

        // 2. task output: 
        if (allRedundantRounds.size() != 0) {
            data.equalRoundCheck(equalRedundantRound(usefulRounds, allRedundantRounds), allRedundantRounds.get(0));
        }

        // printing out the input data
        data.printInputData(filepath);
        data.printAmountOfSolutions(AmountOfSolutions);
        data.printRuntime(start, System.nanoTime());
    }

    private static ArrayList<int[]> intToBitArrays(int digits){
            ArrayList<int[]> BitArrays = new ArrayList<>();

            if ( digits == 0) {
                BitArrays.add(new int[0]);
            }

            for (int i = 0; i < Math.pow(2, digits) ; i++){
                int num = i;
                int[] bitArray = new int[digits];

                for (int j = 0; j < digits; j++){
                    bitArray[j] = num % 2;
                    num /= 2;
                }
            BitArrays.add(bitArray);
            }

        return BitArrays;
    }

    private static int sumOfWonRounds(int[] bitArray, int[] pointsPerRound){
        int sumOfWonRounds = 0;

        for (int i = 0; i < bitArray.length; i++) {
            if (bitArray[i] == 0 ) {
                continue;
            } else if (bitArray[i] == 1) {
                sumOfWonRounds += pointsPerRound[i];
            }
        }

        return sumOfWonRounds;
    }

    private static ArrayList<Integer> neededUsedRounds (ArrayList<PlaythroughEnd> reachesWinPoints, int[] pointsPerRound) {
        PointsToWinDPtm DP = new PointsToWinDPtm(0, 0, pointsPerRound, 0);
        ArrayList<Integer> usedRounds = new ArrayList<>();

        for (PlaythroughEnd playthroughEnd : reachesWinPoints) {
            if (DP.redundantRound(playthroughEnd) == -1) {
                for (int i : playthroughEnd.usedRounds) {
                    usedRounds.add(i);
                }
            }
        }

        return usedRounds;
    }

    private static Boolean equalRedundantRound (HashSet<Integer> allUsedRounds, ArrayList<Integer> allRedundantRounds) {    
        int equalround = -1;

        if (allRedundantRounds.size() == 0) {
            return false;
        } else if (allRedundantRounds.size() != 1) {
            for (int i = 0; i < allRedundantRounds.size() - 1; i++) {
                if (allRedundantRounds.get(i) != allRedundantRounds.get(i + 1)) {
                    return false;
                }
            }
        }

        for (int usedRound : allUsedRounds) {
            if (usedRound == allRedundantRounds.get(0)) {
                return false;
            }
        }
        

        return true;
    }
}


