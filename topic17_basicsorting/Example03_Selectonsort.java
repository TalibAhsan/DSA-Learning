package topic17_basicsorting;

public class Example03_Selectonsort {
    static void print(int[] arr) {
        for (int ele : arr)
            System.out.print(ele + " ");
        System.out.println();
    }
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {10, -2, 54, -25, 63};
        int n = arr.length;
        print(arr);
        //selection sort
        for (int i = 0; i < n ; i++) {
            int min = Integer.MAX_VALUE;
            int indx = -1;
            for (int j = i; j < n; j++) {
                if (arr[j] < min) {
                    min = arr[i];
                    indx = j;
                }

            }
            swap(arr, i, indx);

        }
        print(arr);
    }
}



