package topic16_strings;

public class Example09_lowerUppercase {
    public static void main(String[] args) {
        String s = "Talib is 20 year old boy";
      //  System.out.println(s.toLowerCase());
       // s.toLowerCase(); nothing will happen
        s  = s.toLowerCase();
        System.out.println(s);
        System.out.println(s.toUpperCase());

        String d = "abc";
        String v = "xyz";
        System.out.println(d.concat(v));
        System.out.println(d);
        v = v.concat(d);
        System.out.println(v);
    }
}
