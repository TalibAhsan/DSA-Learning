package topic15_twodimensionalarrays;

public class Example07_SumArray {
    public static void main(String[] args) {
        int [][] arr= {{14,25,45},{12,10,13},{14,78,52,}};
        int mx=Integer.MIN_VALUE;
        int sum=0;
        int n= arr.length;
        int m=arr[0].length;
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
              //  mx= Math.max(mx,arr[i][j]);
                sum +=arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
