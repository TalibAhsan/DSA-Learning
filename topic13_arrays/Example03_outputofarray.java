package topic13_arrays;

import java.util.Scanner;

public class Example03_outputofarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr []  =new int[6];
        for(int i=0;i<=4;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<=4;i++){
            System.out.print(arr[i]+" ");
        }




    }
}
