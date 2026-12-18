package topic18_recursion;

import java.util.Scanner;

public class Example03_printIncresiung {
    static int n ;
    public static void print(int x) {
        if(x==n) return;//(x>n) base case
        System.out.println(x); //work
        print(x + 1); //call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n :");
         n = sc.nextInt();
        print(1);
    }
}
