package topic14_arraypractice;

public class Example02_MinArray {
    public static void main(String[] args) {
        int min = Integer.MAX_VALUE;
        int [] arr = {10,45,78,36,56,14,25,};
        int n = arr.length;
        for (int i = 0; i <n ; i++) {
            if(arr[i]<min) min = arr[i];
            System.out.println(min);

        }
    }
}
