package topic13_arrays;

public class Example07_minInArray {
    public static void main(String[] args) {
        int [] arr = {10,23,43,54,56,12,7};
        int n = arr.length;
        int lst = Integer.MAX_VALUE;
        for (int i = 0; i <n ; i++) {
            if(arr[i]<lst) lst = arr[i];

        }
        System.out.println("last element:"+lst);
    }
}
