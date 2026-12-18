package topic13_arrays;

public class Example18_roolnumber {
    public static void main(String[] args) {
        int arr[]={15,17,25,78,69,35,85,12};
        int n=arr.length;
        for (int i = 0; i <n ; i++) {
            if(arr[i]<=35){
                System.out.print(i+" ");
            }

        }
    }
}
