package topic12_ooppractice;

public class Example01_studentclass {
    //creating a new data type


    public static void fun(Example02_student x){
        System.out.println(x.name);
        return;
    }
    public static void change(Example02_student y){
       y.name = "ahsan";

    }
    public static void main(String[] args) {
        Example02_student x = new Example02_student();//declaration
    //    System.out.println(x.percentage);
//
//       x.name = "talib";
//        x.roolno = 52;
//        x.percentage = 41.14;
//      Example02_student y = new Example02_student();
//       y.name = "aryan";
//       y.roolno = 45;
//       y.percentage = 45.21;
//       System.out.println(y.name);
//      // fun(x);
//        change(y);
      //  System.out.println(y.name);

    }
}
