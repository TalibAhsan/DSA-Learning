package topic18_recursion;

import java.util.ArrayList;

public class Example21_subset {
    static ArrayList<String> arr = new ArrayList<>();//global
    public static void printSubsets(int i,String s,String ans){
        if(i==s.length()) {
          //  System.out.println(ans);
            arr.add(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubsets(i+1,s,ans);// not take
        printSubsets(i+1,s,ans+ch); // take

    }
    public static void main(String[] args) {
        String s  ="abcd";
        printSubsets(0,s,"");
        System.out.println(arr);

    }
}
