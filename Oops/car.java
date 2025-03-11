package Oops;

public class car extends vechile {
    String colour;
    void start(){
        super.start();
        System.out.println(this);
        System.out.println(this.modal+"car is starting");
    }
    car(){
        super();
        System.out.println("car is being created");
    }
    public static void main(String[] args) {
        car obj = new car();
        obj.wheelscount = 4;
        obj.modal = "i10";
        obj.start();
        obj.colour = "red";
    }
}
