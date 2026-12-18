package topic16_strings;

public class Example06_IndexOf {
    public static void main(String[] args) {
        String s = "talib Ahsan";
        System.out.println(s.indexOf('A'));
        System.out.println(s.lastIndexOf('a'));
        String a = "abchhh";
        String b = "abc";
        System.out.println(a.compareTo(b));
        String c = "physics wallah skills";
        System.out.println(c.contains("y"));
        System.out.println(c.startsWith("h"));
        System.out.println(c.endsWith("s"));
    }
}
