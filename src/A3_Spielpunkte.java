import java.util.ArrayList;
import java.util.HashSet;


public class A3_Spielpunkte {
    public static void main(String[] args) throws Exception {

    // mystisch herausfinden, wie man FilePaths übergibt: 

    //if (args == null || args.length == 0) {
    //    System.err.println("no passed filepath");
    //   return;
    //}

    //String filepath = args[0];
    String filepath = "C:\\Users\\arkro\\OneDrive\\Documents\\Java Projekte\\Java BWINF übung\\BWINF_45\\A3_Spielpunkte_1\\Example_Files_BWINF\\punkte00.txt";
    String[] gameData = new FileReader().AllLinesToString(filepath);
    
    // Eingelesene Werte in richtige Datenformate bringen
    int rounds = Integer.parseInt(gameData[0]);
    int[] pointsPerRound = new int[rounds];
    for (int i=1; i <= rounds; i++) {
        pointsPerRound[i - 1] = Integer.parseInt(gameData[i]);
    }
    int winPoints = Integer.parseInt(gameData[gameData.length - 1]);

    // main program:

    ArrayList<ArrayList<PlaythroughEnd>> reachesWinPoints = new ArrayList<>();
    for (int round = 0; round < rounds; round++){
        HashSet<int[]> bitArrays = intToBitArrays(round);

        // Für jede Runde alle möglichen Stände, die die Runde haben kann berechnen + Summe aus dem möglichen Verlauf
        for (int[] bitArray : bitArrays){
            // playthroughstates müssen nacher mit den Playthroughends verbunden ausgegeben werden(also eigentlich im innenren Loop)
            Boolean[] playthrough = playthroughState(bitArray, rounds);
            int sumOfWonRounds = sumOfWonRounds(playthrough, pointsPerRound);

            // für den geradigen Verlauf die möglichen Enden berechnen, die auf winPoints kommen
                reachesWinPoints.add(pointsToWinDPtm(sumOfWonRounds, round, new ArrayList<>() , pointsPerRound, winPoints));

                // testing 
                for(ArrayList<PlaythroughEnd> i : reachesWinPoints){
                for (PlaythroughEnd j : i) {
                    System.out.println("round: " + round);
                    System.out.println("playthroughstate:");
                    for (Boolean z : playthrough) {
                        System.out.print(z + " ");
                    }
                    System.out.println("");
                    System.out.println("overshoot: " + j.overshoot);
                    for (int n : j.usedRounds) {
                        System.out.print(n + " ");
                    }
                    System.out.println(" ");
                    System.out.println(" ");
        }
            // testausgabe von Ergebnissen 
            // immernoch diverse Probleme mit der Berechnung 
            // Von den gespeicherten verlaufen, die überflüssige Runde berechnen und die Lösung pro Runde ausgeben
            
            
                    
                    /* int redundantRound;
                    if (j.overshoot > 0) {
                        redundantRound = redundantRound(j, pointsPerRound);
                        if (redundantRound == -1) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                    */
                    /* 
                    System.out.println("current round: " + round);
                    System.out.print("usedRounds: ");
                    for (int n : j.usedRounds) {
                        System.out.print(n + " ");
                    }
                    System.out.println(" ");
                    System.out.println("overshoot: " + j.overshoot);
                    System.out.println("redundant round: " + redundantRound);
                    System.out.println(" ");
                    System.out.println(" ");
                    */
                    /* 
                 Ausgeben werden müssen ( jeweils Zusammen ) ; 
                Runde, bereits gewonnene Runden, runden die in Kombination noch gewonnen werden können
                um WinPoints zu erreichen, Runde die dabei unnötig gewesen wäre (chronologisch) 
                
                Das braucht: momentane Runde, momentanes Playthrough Bool-Array, usedRounds des Playthrough ends und die zugehörige
                redundant round 
            
                } */ 
            }
            
     
        }
    }
}

private static HashSet<int[]> intToBitArrays(int digits){
        HashSet<int[]> BitArrays = new HashSet<>();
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

            for (int i = 0; i < bitArray.length; i++){
                if (bitArray[i] == 1){
                    playthrough[i] = true;
                } else if (bitArray[i] == 0){
                    playthrough[i] = false;
                }
            }
            for (int i = rounds-1; i >= bitArray.length; i--){
                playthrough[i] = null;
            }    
        return playthrough; 
    }

    private static int sumOfWonRounds(Boolean[] playthrough, int[] pointsPerRound){
        int sumOfWonRounds = 0; 
        for (int i = 0; i < pointsPerRound.length; i++){
            if (playthrough.length == 0) {
                continue;
            } else if (playthrough[i] == null || playthrough[i] == false){
                continue;
            } else if (playthrough[i] == true){
                sumOfWonRounds += pointsPerRound[i];
            }
        }
        return sumOfWonRounds; 
    }

    private static ArrayList<PlaythroughEnd> pointsToWinDPtm(int sumOfWonRounds, int round, ArrayList<Integer> EmptyUsedRounds , int[] pointsPerRound,int winPoints){
        ArrayList<PlaythroughEnd> reachesWinPoints = new ArrayList<>();
        ArrayList<Integer> usedRounds = new ArrayList<>(EmptyUsedRounds);

        int nextRound = round + 1;
        if(nextRound >= pointsPerRound.length){
            return reachesWinPoints;
        }

        // schatzie soll eigentlich alle kombinationen vom geradigen stand aus zu WinPoints zu kommen ausgeben, tut schatzie aber nicht 
        if (sumOfWonRounds + pointsPerRound[nextRound] >= winPoints) {
            usedRounds.add(nextRound);
            reachesWinPoints.add(new PlaythroughEnd(overshoot(pointsPerRound, new ArrayList<>(usedRounds) , winPoints, sumOfWonRounds), new ArrayList<>(usedRounds)));
            usedRounds.remove(usedRounds.size()-1 );
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds, nextRound, new ArrayList<>(usedRounds) , pointsPerRound, winPoints));
        } else {
            // diese Runde überspringen und einmal behalten
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds, nextRound, new ArrayList<>(usedRounds), pointsPerRound, winPoints));
            usedRounds.add(nextRound);
            reachesWinPoints.addAll(pointsToWinDPtm(sumOfWonRounds + pointsPerRound[round], nextRound, new ArrayList<>(usedRounds), pointsPerRound, winPoints));
        }
        return reachesWinPoints; 
    }

    private static int redundantRound(PlaythroughEnd reachesWinPoints, int[] pointsPerRound){
        
        int redundantRound = -1;
        for (int j = 0; j < reachesWinPoints.usedRounds.size(); j++){
            // this can only happen once if the dp functions as should, except when rounds have the same Pointvalue !!
            if (reachesWinPoints.overshoot <= pointsPerRound[reachesWinPoints.usedRounds.get(j)]){
                redundantRound = reachesWinPoints.usedRounds.get(j);
            }
        }
        return redundantRound;
    }
    

    private static int overshoot(int[] pointsPerRound, ArrayList<Integer> usedRounds, int winPoints, int sumOfWonRounds){
        int sum = sumOfWonRounds;
        for (int round : usedRounds){
            sum += pointsPerRound[round];
        }
        return sum - winPoints; 
    }

}



