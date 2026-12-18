package topic16_strings;

public class Example05_equal {
    public static void main(String[] args) {
        String s = "abcde";
        String a = "abcde";
        String b = new String(s);
        String c = "abc";
        c = c +"de";
        System.out.println(s==c);
        System.out.println(a.equals(b));
    }
}
