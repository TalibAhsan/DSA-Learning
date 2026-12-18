
import java.util.Scanner;

public class Example02_print_5_times {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value:");
        int n = sc.nextInt();
        int i = 1;
       // print(i,n);
       print1(n);

    }
    // static void print(int i, int n){
    //     if(i>=n)return;
    //     //System.out.println("talib");
    //     System.out.print(i+" ");
    //     print(i+1,n);
    // }
    //reverse number
    static void print1(int n){
        if(n<1)return;
        System.out.println(n+" ");
        print1(n-1);

    }
    
}

