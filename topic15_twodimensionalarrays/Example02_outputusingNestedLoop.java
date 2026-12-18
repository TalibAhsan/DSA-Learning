package topic15_twodimensionalarrays;

import java.util.Scanner;

public class Example02_outputusingNestedLoop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][] arr= new int [2][2];
        int n= arr.length;
        int m= arr[0].length;
        System.out.println("enter number: ");
        // input of 2d array
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
               arr[i][j]=sc.nextInt();

            }
        }
// output of 2d array
        for (int i = 0; i <n; i++) {
            for (int j = 0; j <m; j++) {
                System.out.print(arr[i][j]+ " ");

            }
            System.out.println();
        }
    }
}
