package topic26_advancedsorting;

public class Example03_quick {
    public static void swap(int [] arr,int i ,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void print(int [] a){
        for(int ele: a){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static int  partion(int [] a,int lo,int hi ){
        int pivot = a[lo],pivotIdx = lo;
        int smallerCount = 0;
        for (int i = lo+1; i <=hi ; i++) {
            if(a[i]<=pivot) smallerCount++;
        }
        int correctIndx = pivotIdx + smallerCount;
        swap(a,pivotIdx,correctIndx);
        //partion
        int i=lo, j = hi;
        while(i<correctIndx && j>correctIndx){
            if(a[i]<=pivot) i++;
            else if (a[j]>pivot)j--;
            else if (a[i]>pivot && a[j]<=pivot) {
                swap(a,i,j);

            }

        }
        return correctIndx  ;
    }

    public static void quicksort(int [] a,int lo,int hi){
        if(lo>=hi) return;
        //pivot (arr[lo] ka sahi jagah rakho
        //left part
    int idx =  partion(a,lo,hi);
    quicksort(a,lo,idx-1);
    quicksort(a,idx+1,hi);
    }
    public static void main(String[] args) {
        int [] a = {10,45,12,63,15,24,58};
        int n = a.length;
       print(a);
       quicksort(a,0,n-1);
       print(a);

    }
}
