package topic23_hashmap;

import java.util.HashSet;

public class Example03_basicset {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        //insert :tc = 0(1)
        set.add(20);
        set.add(120);
        set.add(220);
        System.out.println(set);
        set.add(50);
        System.out.println(set);
        System.out.println(set.contains(50));
        System.out.println(set.size());
        set.remove(220);
        System.out.println(set +" " + set.size());
        Object [] arr = set.toArray();
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();


    }


}
