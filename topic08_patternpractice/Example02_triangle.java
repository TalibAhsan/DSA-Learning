package topic08_patternpractice;

import java.util.Scanner;

public class Example02_triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n: ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        for (int i = 1; i <m ; i++) {
            for (int j = 1; j <i;j++){
                System.out.print(2*j-1 +" "   );
            }
            System.out.println();
        }
    }
}
