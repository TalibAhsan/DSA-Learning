package topic14_arraypractice;

import java.util.Scanner;

public class Example01_initlazeAndDeclaration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size:");
        int x = sc.nextInt();
        int [] arr = new int[x];
        System.out.print("enter array element:");
        for (int i = 0; i <x ; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i <x ; i++) {
            System.out.print( arr[i]+" ");
        }
             }
}
