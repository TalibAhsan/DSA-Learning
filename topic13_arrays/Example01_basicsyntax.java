package topic13_arrays;

import java.util.Scanner;

public class Example01_basicsyntax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array:");
        int n = sc.nextInt();
        int [] arr=new int[n];
//        arr[0]=100;
//        arr[1]=50;
//        arr[2]=40;
//        arr[3]=30;
//        arr[4]=10;
//        //output of array
//        System.out.println(arr[0]+" ");
//        System.out.println(arr[1]+" ");
//        System.out.println(arr[2]+" ");
//        System.out.println(arr[3]+" ");
//        System.out.println(arr[4]+" ");
        //inner loop
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        //outer loop
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }



    }
}
