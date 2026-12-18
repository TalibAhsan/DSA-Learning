package topic18_recursion;

public class Example13_arrayTraversal {
    public static void print(int i,int [] arr){
        if(i==arr.length) return;
        System.out.print(arr[i]+" ");
        print(i+1,arr);
    }
    public static void main(String[] args) {
        int [] arr = {10,22,10,11,23,45,56,78,};
        print(0,arr);
    }
}
