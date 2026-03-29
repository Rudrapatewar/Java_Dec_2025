package Exception;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1 {

    public static void main(String[] args)throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter company name :");
        String cmp = br.readLine();
        System.out.println("Company name : "+ cmp);
        br.close(); //Exception

        System.out.println("Enter company location");
        String loc = br.readLine();
        System.out.println("Company loaction : "+ loc);
    }
}
