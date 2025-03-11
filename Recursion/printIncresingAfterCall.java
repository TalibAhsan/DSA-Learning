package Recursion;

import java.util.Scanner;

public class printIncresingAfterCall {
    public static void print(int n){
        if(n==0) return ; //base case
     //   print(n-1); //call
        System.out.println(n);  //work
        print(n-1); //call

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n");
        int m = sc.nextInt();
        print(m);

    }
}
