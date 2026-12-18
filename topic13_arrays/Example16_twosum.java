package topic13_arrays;

public class Example16_twosum {
    public static void main(String[] args) {
        int [] arr = {1,4,5,2,6,7};
        int x = 8;
        int n = arr.length;
        for (int i = 0; i <n ; i++) {
            for (int j = i+1; j <n ; j++) {
                if(arr[i]+arr[j]==x) System.out.println(arr[i]+" "+arr[j]);
            }

        }

    }
}
