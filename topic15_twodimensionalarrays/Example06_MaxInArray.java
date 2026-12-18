package topic15_twodimensionalarrays;

public class Example06_MaxInArray {
    public static void main(String[] args) {
        int [][] arr = {{12,24,8},{54,64,87},{21,98,22}};
        int m = arr.length;
        int n = arr[0].length;
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <n ; j++) {
              //  if(arr[i][j]>mx){
                //    mx = arr[i][j];
                //}
                mx = Math.max(arr[i][j],mx);
            }
        }
        System.out.println(mx+" ");
    }
}
