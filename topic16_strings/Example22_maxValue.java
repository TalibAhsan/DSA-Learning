package topic16_strings;

public class Example22_maxValue {
    public static void main(String[] args) {
       String [] arr = {"4512","4163","54544","61401968"};
       int mx = Integer.parseInt(arr[0]);
        for (int i = 0; i <arr.length ; i++) {
            int n = Integer.parseInt(arr[i]);
            mx = Math.max(mx,n);

        }
        System.out.println(mx);
    }

}
