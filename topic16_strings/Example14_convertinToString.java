package topic16_strings;

import java.util.Scanner;

public class Example14_convertinToString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
       // String m = " "+s;
        //String m = Integer.toString(s);
        String r = "" + s;

        System.out.println(r);
        System.out.println(r.length());

    }
}
