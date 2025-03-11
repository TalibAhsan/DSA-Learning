package String;

import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter string:");
        String m=sc.nextLine();
        int count = 0;
        int n = m.length();
        for (int i = 0; i <n ; i++) {
            char ch = m.charAt(i);
            if(isvowel(ch)==true) count++;

        }
        System.out.println(count);
    }

    public static boolean isvowel(char ch) {
        if(ch=='a'|| ch=='A') return true;
        if(ch=='e'|| ch=='E') return true;
        if(ch=='i'|| ch=='I') return true;
        if(ch=='o'|| ch=='O') return true;
        if(ch=='u'|| ch=='U') return true;
        return false;
    }
}
