package topic11_oop;

public class Example05_methodOverloading {
    public static void main(String[] args) {
        greet obj=new greet();
      //  obj.greetings();
    //  obj.greetings("talib");
        obj.greetings( "talib" , 5);
    }
}

class greet{
    void greetings(){
        System.out.println("hello good morning" );
    }
    void greeting(String name){
        System.out.println(" hello " + name + " good mornig"+" ");
    }
    void greetings(String name,int count){
        for (int i = 0; i <count ; i++) {
            System.out.println(" hello " + name +" good morning" +" ");
        }
    }

}
