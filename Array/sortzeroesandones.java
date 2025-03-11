package Array;

public class sortzeroesandones {
    public static void main(String[] args) {
       int[] arr = {0,0,1,0,1,1, 0, 1, 1};
   //     int i;
        int n = arr.length;
//        int noOfZeros = 0;
//        for ( i = 0; i < n; i++) {
//            if (arr[i] == 0) noOfZeros++;
//        }
//        for(i=0;i<n;i++){
//            if(i<noOfZeros) arr[i]=0;
//            else arr[i]=1;
//
//
//        }
        int i=0, j= n-1;
        while(i<j){
            if(arr[i]==0) i++;
            if(arr[i]==1) j--;
            if(i>j)break;
            if(arr[i]==1 && arr[j]==0){
                arr[i]=0;
                arr[j]=1;
                i++;
                j--;
            }
        }
        for ( j = 0; j <n ; j++) {
            System.out.print(arr[j]+" ");
        }



    }
}
