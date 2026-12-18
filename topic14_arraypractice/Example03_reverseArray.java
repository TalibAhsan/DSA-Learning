package topic14_arraypractice;

public class Example03_reverseArray {
    public static void main(String[] args) {
        int [] arr = {10,45, 78,63,95,23,12,69,};
        int n = arr.length;
        for (int i = 0; i <n ; i++) {
            System.out.print(arr[i]+" ");
        }
        int i = 0,j = n-1;
        while(i<=j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]  = temp;
            i++;
            j--;
        }
        System.out.println();
        for (int i1 = 0; i1 <n ; i1++) {
            System.out.print(arr[i1]+" ");

        }
    }

}
