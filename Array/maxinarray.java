package Array;

public class maxinarray {
    public static void main(String[] args) {
        int []arr={12,45,78,36,46};
        int n=arr.length;
        int max=Integer.MIN_VALUE; //max = arr[0]
        for (int i = 1; i <n ; i++) {
            if (arr[i] > max) max = arr[i];
        }
       int smax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>smax && arr[i]!=max) smax=arr[i];

        }
        System.out.println( max  + " maxvalue");
        System.out.print( smax  + " smaxvalue");
    }
}
