package topic15_twodimensionalarrays;

public class Example09_transposeOfMatrix {
    public static void main(String[] args) {
        //1 2
        //3 4
        //5 6
        int [][] arr= {{1,2},{3,4},{5,6}};
        int m= arr.length, n=arr[0].length;
        for (int i = 0; i <n ; i++) {
            for (int j= 0; j < m; j++) {
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
            int [][] transpose = new int[n][m];
            for (int j = 0; j <n ; j++) {
                for (int k = 0; k <m ; k++) {
                    transpose[i][j] = arr[j][i];

                }

            }
        }
    }
}
