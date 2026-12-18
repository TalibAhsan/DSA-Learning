package topic26_advancedsorting;

public class Example01_mergeTwoSortedArray {
    public static void print(int [] arr){
        for(int ele :arr){
            System.out.print (ele+" ");
        }
        System.out.println();

    }
    public static void merge(int [] a,int [] b,int [] c ){
        int i =0,j=0,k=0;
        while(i<a.length && j<b.length) {
            if (a[i] <= b[j]) {
                c[k] = a[i];
                i++;
                k++;
            } else {
                c[k] = b[j];
                j++;
                k++;
            }
        }
            if(i==a.length){
                while(j<b.length) c[k]=b[j];
                j++;
                k++;
            }
            if(i==b.length){
                while(j<a.length) c[k]=a[i];
                i++;
                k++;
        }
    }
        public static void main(String[] args) {
        int [] a = {12,47,58,69,89};
        int [] b = {21,46,52,78,96,102};
        print(a);
        print(b);
        int [] c = new int[a.length+b.length];
        merge(a,b,c);
        print(c);

    }
}
