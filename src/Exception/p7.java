//Input Missmatch & Number Formate Exception
package Exception;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p7 {

    static void userInput()throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter empId");
        int empId = Integer.parseInt(br.readLine()); // exception if we enter anything except int
        System.out.println("EmpId :"+ empId);
    }

    public static void main(String[] args) throws IOException {

        System.out.println("Start main");
        userInput();
        System.out.println("End main");
    }

}
