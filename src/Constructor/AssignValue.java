package Constructor;

import java.util.Scanner;

class Employee{
    int empId;
    String empName;

    Employee(int empId , String empName){  // the values are assigned using the Constructor
        this.empId = empId;
        this.empName = empName;
    }

    void empInfo(){
        System.out.println(empId);
        System.out.println(empName);
    }
}

public class AssignValue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id");
        int empid = sc.nextInt();

        System.out.println("Enter the employee name");
        String empName = sc.next();

        Employee obj = new Employee(empid , empName);
        obj.empInfo();
    }
}
