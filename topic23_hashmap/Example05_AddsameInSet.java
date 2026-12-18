package topic23_hashmap;

import java.util.HashSet;

public class Example05_AddsameInSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("talib");
        set.add("talib");
        set.add("talib");
        set.add("talib");
        System.out.println(set+" " +set.size());


    }
}
