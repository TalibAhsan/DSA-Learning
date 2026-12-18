package topic13_arrays;

public class Example12_productofArray {
    public static void main(String[] args) {
        int [] arr = {10,12,34,51};
        int n = arr.length;
        int product = 1;
        for (int i = 0; i <n ; i++) {
            product=product*arr[i];

        }
        System.out.println(product);
    }
}
