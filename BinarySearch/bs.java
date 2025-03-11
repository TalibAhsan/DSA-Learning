package BinarySearch;

public class  bs {
    public static void main(String[] args) {
        int [] arr = {41,45,78,114,120,145,190};
        int n = arr.length;
        int lo = 0,hi = n-1;
        int target = 12;
        boolean flag = false;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]<target) lo = mid+1;
            else if (arr[mid]>target) {
                hi = mid-1;
            } else if (arr[mid]==target) {
                flag = true;
                break;
            }

        }
        if(flag==true) System.out.println("target");
        else System.out.println("not target");

    }
}
