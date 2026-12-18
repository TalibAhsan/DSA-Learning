package topic15_twodimensionalarrays;

public class Example10_transformIntotranspose {
    public static void print(int[][] arr){
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [][] arr = {{12,23,34},{34,54,65},{12,32,13}};
        int m = arr.length, n = arr[0].length;
        print(arr);
        //transpose
        for (int j = 0; j <m; j++) {
            for (int k = 0; k <j ; k++) {
                int temp = arr[j][k];
                arr[j][k] = arr[k][j];
                arr[k][j] = temp;

            }

        }
        print(arr);
        //rotate reverse each row
        for (int i = 0; i <m ; i++) {
            int a = 0, b = m-1;
            while(a<=b){
                int temp = arr[i][a];
                arr[i][a] = arr[i][b];
                arr[i][b] = temp;
                a++;
                b--;
            }

        }
        print(arr);

    }
}
