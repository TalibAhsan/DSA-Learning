package topic13_arrays;



public class Example19_fouth_number {
    public static void main(String[] args) {
        int [] arr = {12,34,23,65};
        System.out.println(arr[0]);
        change(arr);
        System.out.println(arr[0]);
       

    }
    public static void change(int [] x){
    x[0] = 49;

}


}