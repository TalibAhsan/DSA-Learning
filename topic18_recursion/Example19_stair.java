package topic18_recursion;

import java.util.Scanner;

public class Example19_stair {
    public static int Example19_stair(int n){
        if(n==1) return n;
        if(n==3) return 2;
        if(n<0) return 0;
        return Example19_stair(n-1)+Example19_stair(n-3);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n :");
        int n = sc.nextInt();
        System.out.println(Example19_stair(n));
    }
}
