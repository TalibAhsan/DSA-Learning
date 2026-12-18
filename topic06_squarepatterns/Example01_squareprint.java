package topic06_squarepatterns;

import java.util.Scanner;

public class Example01_squareprint {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n: ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*  ");

            }
            System.out.println();
        }
    }
}
