package topic11_oop;

public class Example04_vechile   {


    int wheelscount;
    String modal;

    Example04_vechile(){
        System.out.println("creating a Example04_vechile instance");
    }
    Example04_vechile(int wheelscount){
        this.wheelscount = wheelscount;
        System.out.println("creating Example04_vechile with wheels");
    }
        void start(){
            System.out.println("vecile is starting");
        }
    }

