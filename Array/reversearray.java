package Array;

public class reversearray {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50,60,70};
        int n= arr.length;
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //reverse
//        for (int i = 0; i <arr.length /2; i++) {
//            int j=n-1-i;
//            int temp=arr[i];
//            arr[i]=arr[j];
//            arr[j]=temp;

//        }
       // int i=1,j=5;//part of swap
        int i=0,j=n-1;
        while (i<=j){
            swap(arr,i,j);//int temp = arr[i];
            i++;  //arr[i]=arr[j];
            j--; //arr[j] = temp;
        }
        for (i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }

    }
    public static void swap(int [] arr,int i,int j){
        int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

    }

}
