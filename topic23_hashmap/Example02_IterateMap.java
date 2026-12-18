package topic23_hashmap;

import java.util.HashMap;

public class Example02_IterateMap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("talib", 83);
        map.put("inamul", 84);
        map.put("junaid", 85);
        for(String Key : map.keySet()){
            int val = map.get(Key);
            System.out.println(Key+" "+ val);
        }
        System.out.println();
        for(int val:map.values()){
            System.out.println(val);
        }
        System.out.println();
        for(Object pair: map.entrySet()){
            System.out.println(pair);
        }

    }
}
