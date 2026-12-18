package topic23_hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;

public class Example04_setIterate {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(40);
        set.add(79);
        set.add(24);
        System.out.println(set);
        for (int ele : set) {
            System.out.print(ele + " ");
        }
        System.out.println();
        set.clear();
        System.out.print(set);
    }
}
