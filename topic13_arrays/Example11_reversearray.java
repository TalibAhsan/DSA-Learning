package topic13_arrays;

public class Example11_reversearray {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40,50,60,70};
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //Two pointer
        int i = 0, j = n-1;
        while(i<=j){
            swap(arr,i,j);
            i++;
            j--;
        }

        for (int k = 0; k <n ; k++) {
            System.out.print(arr[k]+" ");
        }

    }
    public static void swap(int[] arr,int i,int j){
        int temp =  arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
