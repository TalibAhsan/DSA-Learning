package topic14_arraypractice;

public class Example04_secondMaxArray {
    public static void main(String[] args) {
        int [] arr = {12,798,45,669,32,46,41,58,49,37};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i <n  ; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
            int smax = Integer.MIN_VALUE;
            for (int i = 0; i <n ; i++) {
                if(arr[i]>smax && arr[i]!=max){
                    smax = arr[i];
            }
            }
            System.out.println(max+" ");
            System.out.println(smax+" ");

        }
    }

