package TwoDimensionalArray;

public class addTwoMatruix {
    public static void main(String[] args) {
        int[][] arr = {{12, 45}, {47, 96}, {5, 89}, {45, 78}};
        int[][] brr = {{12, 4}, {78, 85}, {96, 52}, {52, 63}};
        int n = arr.length;
        int m = brr[0].length;
        int[][] rest = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                rest[i][j] = arr[i][j] + brr[i][j];
                System.out.print(rest[i][j] + " ");
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(rest[i][j] + " ");
            }
            System.out.println();
        }
    }
}

