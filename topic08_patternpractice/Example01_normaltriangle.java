package topic08_patternpractice;

import java.util.Scanner;

public class Example01_normaltriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      System.out.println("enter n: ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        for(int i=1;i<=m;i++){
            for (int j = 1; j <=n ; j++) {
                System.out.print((char) (i+65)+" ");

            }
            System.out.println();

        }
    }
}
