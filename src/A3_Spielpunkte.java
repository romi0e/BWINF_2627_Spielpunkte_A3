import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;

public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();

    //    if (args == null || args.length == 0) {
    //        System.err.println("no passed filepath");
    //        return;
    //    }

    //    String filepath = args[0];

        String filepath = Path.of("Example_Files_BWINF", "Punkte01.txt").toString();
        String[] inputData = FileReader.AllLinesToString(filepath);

        // System.setOut(new PrintStream(Path.of("Dokumentation","Punkte05_Solutions").toString()));
    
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
        HashSet<Integer> allRedundantRounds = new HashSet<>();
        HashSet<Integer> neededRounds = new HashSet<>();

        for (int round = 0; round < rounds; round ++) {

            ArrayList<int[]> bitArrays = intToBitArrays(round);
            for (int[] bitArray : bitArrays) {
                int sumOfWonRounds = sumOfWonRounds(bitArray, pointsPerRound);

                ArrayList<OutputLog> outputs = new ArrayList<>();
                if (sumOfWonRounds < winPoints) {
                    PointsToWinDPtm DP = new PointsToWinDPtm(sumOfWonRounds, round, pointsPerRound, winPoints);
                    
                    ArrayList<PlaythroughEnd> reachesWinPointsThisRound = new ArrayList<>(DP.DP(round, sumOfWonRounds, new ArrayList<Integer>()));

                    neededRounds.addAll(allNeededRounds(reachesWinPointsThisRound, pointsPerRound));

                    if (DP.compareRedundantRounds(reachesWinPointsThisRound)) {

                        ArrayList<Integer> redundantRounds = new ArrayList<>(DP.actuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal);
                        redundantRounds.addAll(redundantRounds);
                        allRedundantRounds.addAll(redundantRounds);

                        outputs.add(new OutputLog(round, bitArray, reachesWinPointsThisRound, pointsPerRound, redundantRounds, sumOfWonRounds));
                    }
                    DP.resetActuallyActuallyFinalRedundantRounds_really_reallyThisTime_V_3_Final_V_4_reallyFinal(new HashSet<Integer>()); 
                }
                // output 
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
        HashSet<Integer> alwaysRedundant = new HashSet<>(alwaysRedundant(neededRounds, allRedundantRounds));
        data.printAlwaysRedundant(alwaysRedundant);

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

    private static HashSet<Integer> allNeededRounds (ArrayList<PlaythroughEnd> reachesWinPoints, int[] pointsPerRound) {
        PointsToWinDPtm DP = new PointsToWinDPtm(0, 0, pointsPerRound, 0);
        HashSet<Integer> usedRounds = new HashSet<>();
        ArrayList<Integer> localRedundantRounds;

        for (PlaythroughEnd end : reachesWinPoints) {
            usedRounds.addAll(end.usedRounds);
            localRedundantRounds = DP.redundantRound(end);
            for (int i : end.usedRounds) {
                for (int j : localRedundantRounds) {
                    if (i == j) {
                        usedRounds.remove(j);
                    }
                }
            }
        }

        return usedRounds;
    }

    private static HashSet<Integer> alwaysRedundant (HashSet<Integer> neededRounds, HashSet<Integer> allRedundantRounds) {
        HashSet<Integer> alwaysRedundant = new HashSet<>(allRedundantRounds);

        if (alwaysRedundant.size() == 0) {
            return alwaysRedundant;
        }

        for (int neededRound : neededRounds) {
            for (int redundant : allRedundantRounds) {
                if (neededRound == redundant) {
                    alwaysRedundant.remove(redundant);
                }
            }
        }

        return alwaysRedundant;
    }
}


