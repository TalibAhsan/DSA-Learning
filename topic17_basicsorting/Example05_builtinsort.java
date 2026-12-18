package topic17_basicsorting;

import java.util.Arrays;

public class Example05_builtinsort {
    public static void main(String[] args) {
        int [] arr = {12,45,23,85,74};
        int n =  arr.length;
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        Arrays.sort(arr);// built in method in sort
        for(int ele:arr)
        System.out.print(ele+" ");
    }
}
