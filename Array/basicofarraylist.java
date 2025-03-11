package Array;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class basicofarraylist {
    public static void main(String[] args) {
      //  int []arr=new int[6];
        //double[] brr={12,45,5,63,23};
        ArrayList<Integer> arr=new ArrayList<>(6);
        arr.add(0,10);
        arr.add(1,20);
        arr.add(2,60);
        arr.add(3,80);
        arr.add(4,40);
        arr.add(5,50);
        System.out.println(arr);
        arr.set(2,200);//modify ,change
        System.out.println(arr);
        arr.add(33);//pushback
        System.out.println(arr);
        System.out.println(arr);

    }
}
