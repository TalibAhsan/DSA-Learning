package topic13_arrays;

import java.util.Scanner;

public class  Example10_linearsearch {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("enter the target element:");
        int x = sc.nextInt();
        System.out.print("enter the size of array:");
        int y = sc.nextInt();
        int [] arr = new int[y];
        System.out.print("enter aaray element:");
        for (int i = 0; i <y ; i++) {
            arr[i] = sc.nextInt();
        }
        boolean flag = false;
        for (int i = 0; i <y ; i++) {
            if(arr[i]==x) {
                flag = true;
                break;
            }

        }
        if(flag==true) System.out.print("elemnt found");
        else System.out.print("not found");


    }
}
