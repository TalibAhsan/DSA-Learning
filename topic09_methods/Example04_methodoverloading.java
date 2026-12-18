package topic09_methods;

public class Example04_methodoverloading {
    static void foo(int a){
        System.out.println(a);
    }
    static void foo(int a,int b){
        System.out.println("good morning:" + a + b + " ");
    }
    static void change(int a){
        a = 95;
    }
    static void change2(int[] brr){
        brr [0] = 95;
    }
    static void talib(){

        System.out.println("he is a good guy and he is adeligent boy");

    }
    public static void main(String[] args) {
       // talib();
        //changing the integer
      //   int x = 45;
       // change(x);
        //System.out.println(x);

//int [] marks = {54,45,78,63,36};
//change2(marks);
  //      System.out.println(marks[0]);
        foo(45);
        foo(12,63);

    }
}
