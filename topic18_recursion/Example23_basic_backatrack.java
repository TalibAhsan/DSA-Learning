
import java.util.Scanner;

public class Example23_basic_backatrack {
    public static void main(String[] args) {
        int i = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value:");
        int n = sc.nextInt();
        print(i,n);
    }
    static void print(int i , int n){
        if(i>n) return;
        print(i+1, n);
        System.out.print(i+" ");

    }
    
}
