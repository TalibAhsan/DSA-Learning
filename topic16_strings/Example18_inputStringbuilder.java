package topic16_strings;

import java.util.Scanner;

public class Example18_inputStringbuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println(sb);
        sb.setCharAt(2,'f');
        System.out.println(sb);
    }
}
