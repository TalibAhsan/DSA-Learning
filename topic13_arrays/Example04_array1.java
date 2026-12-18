package topic13_arrays;

import java.util.Scanner;

public class Example04_array1 {
    public static void main(String[] args) {
        int [] arr = new int [4];
        Scanner sc = new Scanner(System.in);
        // arr[0] = 103;
        // arr[1] = 108;
        // arr[2] = 483;
        //System.out.println(arr[1]);
        int x = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = x;
            x++;
            
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
            
        }
    }
    
}
