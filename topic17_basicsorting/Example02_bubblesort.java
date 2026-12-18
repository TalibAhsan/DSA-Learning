package topic17_basicsorting;
public class Example02_bubblesort{
    static void print(int [] arr){
        for (int ele: arr)
            System.out.print(ele+" ");
        System.out.println();
    }
    public static void main(String[] args) {
        int [] arr = {12,45,23,56,85,41};
        int n = arr.length;
        print(arr);
//        //Bubble sort 1
//        for (int x = 0; x <n-1 ; x++) {
//            for (int i = 0; i <n-1; i++) {
//                if(arr[i]>arr[i+1]){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = temp;
//                }
//            }
//        }
//        //Bubble sort 2
//        for (int x = 0; x <n-1 ; x++) {
//            for (int i = 0; i <n-1-x; i++) {
//                if(arr[i]>arr[i+1]){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = temp;
//                }
//            }
//        }
        //Bubble sort optimized
        for (int x = 0; x <n-1 ; x++) {
            boolean flag = true;
            for (int i = 0; i <n-1-x; i++) {
                if(arr[i]>arr[i+1]){
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                    flag = false;
                }
            }
            if(flag==true) break;
        }
        print(arr);

    }
}
