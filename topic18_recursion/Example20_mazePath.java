package topic18_recursion;

import java.util.Scanner;

public class Example20_mazePath {
    public static int maze(int row,int col, int m,int n){
        if(row==m || col==n) return 1;
        int rightways = maze(row,(col+1),m,n);
        int leftways = maze(row+1,col,m,n);
        return rightways+leftways;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter m:");
        int m  = sc.nextInt();
        System.out.print("enter n:");
        int n = sc.nextInt();
        System.out.println(maze(1,1,m,n));
    }

}
