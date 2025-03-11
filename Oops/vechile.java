package Oops;

public class vechile   {


    int wheelscount;
    String modal;

    vechile(){
        System.out.println("creating a vechile instance");
    }
    vechile(int wheelscount){
        this.wheelscount = wheelscount;
        System.out.println("creating vechile with wheels");
    }
        void start(){
            System.out.println("vecile is starting");
        }
    }

