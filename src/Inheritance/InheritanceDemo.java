package Inheritance;

class Company {
    void cmpName(){
        System.out.println("Rudra grp of industries ");
    }
}

class Employee extends Company{
    void empName() {
        System.out.println("ABC");
    }
}

public class InheritanceDemo{

    public static void main(String[] args){

        Employee e = new Employee();
        e.empName();
        e.cmpName();

    }

}


