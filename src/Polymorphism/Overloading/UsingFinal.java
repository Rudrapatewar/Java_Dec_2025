package Polymorphism.Overloading;

public class UsingFinal {

    final void fun(int x){  // Method sign => fun(int)
        System.out.println("In fun 1");
    }

    void fun(float y){    // fun(float)
        System.out.println("In fun 2");
    }
    public static void main(String[] args) {

        UsingFinal obj = new UsingFinal();
        obj.fun(10);
        obj.fun(10.00f);

    }
}
