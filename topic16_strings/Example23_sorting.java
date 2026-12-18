package topic16_strings;

import java.sql.Array;
import java.util.Arrays;

public class Example23_sorting {
    public static void main(String[] args) {
       String s = "talib";
        char [] ch = s.toCharArray();
//        for(char  ele: ch){
//            System.out.print(ele);}
//        System.out.println();
        Arrays.sort(ch);for(char  ele: ch){
           System.out.print(ele);
        }
        System.out.println();
        StringBuilder sb = new StringBuilder("ahsan");
        char [] arr = sb.toString().toCharArray();
        Arrays.sort(arr);
        for(char  ele: arr){
            System.out.print(ele);
        }
        System.out.println();
    }

}
