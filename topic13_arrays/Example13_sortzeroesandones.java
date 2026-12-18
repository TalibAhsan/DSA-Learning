package topic13_arrays;

public class Example13_sortzeroesandones {
    public static void main(String[] args) {
       int[] arr = {0,0,1,0,1,1, 0, 1, 1};

       int n = arr.length;
//        //Method one 1
//        int NoOfZeros = 0, NoOfOnes = 0;
//        for (int i = 0; i <n ; i++) {
//            if(arr[i]==0) NoOfZeros++;
//        }
//        for (int i = 0; i <n ; i++) {
//            if(i<NoOfZeros) arr[i] = 0;
//            else arr[i] = 1;
//        }
//        for (int i = 0; i < n; i++) {
//            System.out.print(arr[i]+" ");
//
//        }
//        System.out.println();
      //Method 2 two pointer
        int i =0,j = n-1;
        while(i<j){
            if(arr[i] == 0) i++;
            if(arr[j] ==1) j--;
            if(arr[i]==1 && arr[j]==0){
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        for (int k = 0; k <n ; k++) {
            System.out.print(arr[k]+" ");

        }





    }
}
