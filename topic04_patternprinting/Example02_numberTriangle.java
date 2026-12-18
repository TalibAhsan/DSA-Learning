package topic04_patternprinting;

import java.util.Scanner;

public class Example02_numberTriangle {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("enter a number:");
        int n = sc .nextInt();
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=i ; j++) {
              System.out.println(j+" ");
              //  System.out.print((char) (j+64) +" "); //alphabettriangle

            }
            System.out.println();

        }

    }
}
