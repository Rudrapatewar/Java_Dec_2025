package Inheritance;

import java.lang.classfile.instruction.StackInstruction;

class BMW{

    int foundationyear =1989;
    String foundationContry = "Germany";

    BMW(){
        System.out.println("Utilmate driving machine");
    }

    void dispBMW(){
        System.out.println("foundation year :"+ foundationyear);
        System.out.println("foundation country :"+ foundationContry);
    }
}

class  Series7 extends BMW{
    String modelName = "740d";

    Series7(){
        System.out.println("Luxuries Driving machine");
    }

    void dispSeries(){
        System.out.println("Model name :"+ modelName);
    }

}
public class Realtime_Example {

    public  static  void main(String[] args){

        Series7 car = new Series7();
        car.dispBMW();
        car.dispSeries();

        Series7 car2 = new Series7();
    }
}
