package Exception;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class FinallyCode {

    public static void main(String[] args) {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new InputStreamReader(System.in));
            String data = br.readLine();
        }catch (Exception e){
            System.out.println("Error occurred");
        }finally {
            try {
                if (br != null){
                    br.close(); // clean up code
                }
            }catch (Exception e){
                System.out.println("Error while closing");
            }
        }
    }
}
