package topic18_recursion;

import java.util.Scanner;

public class Example08_sumReturnType {
    public static int sum(int n){
        if(n==0 || n==1) return n;
        return n+sum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n:");
        int n = sc.nextInt();
      int h =  sum(n);
        System.out.println(h);
    }
}
