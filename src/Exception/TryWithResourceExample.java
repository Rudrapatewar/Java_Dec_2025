package Exception;

import java.io.FileInputStream;

public class TryWithResourceExample {

    public static void main(String[] args) {

        try(FileInputStream fis = new FileInputStream("ExceptionHandlingNotes.txt")) {

            int data = fis.read();
            System.out.println("first byte "+ data);
        }catch (Exception e){
//            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}
