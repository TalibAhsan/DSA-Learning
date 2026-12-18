package topic15_twodimensionalarrays;

import java.util.Scanner;

public class Example05_max2darray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
      //  int [][] arr = {{12,45},{78,89},{52,63},{10,96}};
        int [][] arr = new int[2][2];
        int m = arr.length;
        int n  = arr[0].length;
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                arr[i][j] = sc.nextInt();
                if(arr[i][j]>mx) mx = arr[i][j];

            }

        }
        System.out.println(mx);

    }
}
