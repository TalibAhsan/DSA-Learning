package topic13_arrays;

public class Example05_sunofarray {
    public static void main(String[] args) {
        int [] arr={12,78,13,5,5,45,85,46};
        int sum=0;
        for (int i = 0; i <arr.length ; i++) {
            sum+=arr[i];

        }
        System.out.println(sum);

    }
}
