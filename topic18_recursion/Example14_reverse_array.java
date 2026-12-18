
import java.util.Scanner;

public class Example14_reverse_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the lenght:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("enter the array:");
        for (int i = 0; i <=n-1; i++) {
            arr[i] = sc.nextInt();
        }
        reverse(0,arr,n);
        for (int i = 0; i <=n-1; i++) {
           System.out.print(arr[i]+" ");
        }
    }
    static void reverse(int i,int arr[],int n){
        if(i>=n/2) return;
        //swap
        int temp = arr[i];
        arr[i] = arr[n-i-1];
        arr[n-i-1] = temp;
        reverse(i+1, arr, n);

    }
    
}
