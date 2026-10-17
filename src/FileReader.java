import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileReader {
  
    public static String[] AllLinesToString(String filePath){
        List<String> lines = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), "UTF-8"))) {
            for (int lineNum = 0; lineNum < 3; lineNum++) {
                bufferedReader.readLine();
            }
        


        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.err.println("File does not exist.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Reading failed.");
        }



        return null ;
    }

}
