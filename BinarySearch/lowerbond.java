package BinarySearch;

public class lowerbond {
    public static void main(String[] args) {
        int [] arr = {10,22,46,46,91,93,140,264};
        int n = arr.length;
        int target = 91;
        int lo = 0, hi = n-1;
        int lb = n;
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(arr[mid]>=target){
                lb = Math.min(lb,mid);
                hi = mid -1;
            }
            else lo = mid +1; 
        }
        System.out.println(lb);


    }

}
