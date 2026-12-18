package topic11_oop;

public class Example03_car extends Example04_vechile {
    String colour;
    void start(){
        super.start();
        System.out.println(this);
        System.out.println(this.modal+"Example03_car is starting");
    }
    Example03_car(){
        super();
        System.out.println("Example03_car is being created");
    }
    public static void main(String[] args) {
        Example03_car obj = new Example03_car();
        obj.wheelscount = 4;
        obj.modal = "i10";
        obj.start();
        obj.colour = "red";
    }
}
