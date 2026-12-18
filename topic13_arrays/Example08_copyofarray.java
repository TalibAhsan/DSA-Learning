package topic13_arrays;

import java.util.Arrays;

public class  Example08_copyofarray {
    public static void main(String[] args) {
        int [] arr={12,52,78,63,32};
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int[] brr= Arrays.copyOf(arr,arr.length);
        brr[0]=70;
        System.out.println(arr[0]);
            int [] crr=new int[arr.length];
        for (int i = 0; i <arr.length ; i++) {
            crr[i]=arr[i];

        }
        crr[0]=100;
        System.out.println(arr[0]);
    }
}
