package String;

import java.util.Scanner;

public class convertinToString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
       // String m = " "+s;
        String m = Integer.toString(s);
        System.out.println(m);
        System.out.println(m.length());
    }
}
