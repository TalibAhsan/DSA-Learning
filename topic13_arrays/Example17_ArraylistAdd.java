package topic13_arrays;

import java.util.ArrayList;

public class Example17_ArraylistAdd {
    public static void main(String[] args) {
   //  ArrayList<Integer> arr = new ArrayList<>(); isma capacity nhi diya to isma is tarh sa add krenga ; arr.add(18);
//        arr.add(10);
//        System.out.println(arr.size()+" " + arr);
//        arr.add(29);
//        System.out.println(arr.size()+" " +arr);
//        arr.add(78);
//        System.out.println(arr.size()+" " +arr);
//        arr.remove(1);
//        System.out.println(arr.size()+" "+ arr);
        // ArrayList<Integer> brr = new ArrayList<>(6);// isma capcity diya hai to isma to isma index ka saath (index,value) liktha hai
        //  brr.add(0,10);
        //  brr.add(1,45);
        // System.out.println(brr+" "+ brr.size());

        ArrayList<Integer> arry = new ArrayList<>();
       arry.add(10);
       arry.add(20);
       arry.add(30);
       System.out.println(arry);
      // int [] arr = arry.stream().mapToInt(Integer::intValue).toArray();
       //System.out.println(arr);
       arry.get(1);
       System.out.println(arry.get(1));// get
       System.out.println(arry.set(1, 50));
       System.out.println(arry);

    }
}
