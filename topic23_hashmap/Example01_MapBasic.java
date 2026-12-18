package topic23_hashmap;

import java.util.HashMap;

public class Example01_MapBasic {
    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("talib",83);
        map.put("inamul",84);
        map.put("junaid",85);
        System.out.println(map);
        System.out.println(map.containsKey("talib"));
        System.out.println(map.containsValue(87));
    }



}
