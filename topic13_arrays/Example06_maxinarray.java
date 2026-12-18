

public class Example06_maxinarray {
    public static void main(String[] args) {
       int [] arr = {12,23,05,78,92};
       int n = arr.length;
       int mx = Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            if(arr[i]>mx) mx = arr[i];
        }
        int smx = Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            if(arr[i]>smx && arr[i]!=mx) smx = arr[i];
        }
        System.out.println("max value:" + mx);
        System.out.println("second max value:" + smx);
    }
}
