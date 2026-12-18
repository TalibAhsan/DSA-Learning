package topic13_arrays;

import java.util.Scanner;

public class Example02_iniliazearray {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter size of array: ");
//        int n=sc.nextInt();
//        int arr[]=new int [n];
//        for(int i=0;i<=n-1;i++){
//            arr[i]=sc.nextInt();
//
//        }
//        for(int i=0;i<=n-1;i++){
//            System.out.print(arr[i]+" ");
//        }
        int arr[]={12,45,78,14,45,63,3,5};
        int n=arr.length;
        System.out.println(arr.length);
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }


    }
}
