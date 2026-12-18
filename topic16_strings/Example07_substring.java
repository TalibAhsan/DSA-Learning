package topic16_strings;

public class Example07_substring {
    public static void main(String[] args) {
        String s ="Talib";
//        System.out.println(s.Example07_substring(1));//bcd
//       // System.out.println(s.Example07_substring(2,3));//c
//        System.out.println(s.Example07_substring(0,5));
        for (int i = 0; i <=s.length() ; i++) {
            for (int j = i+1; j <= s.length(); j++) {
                System.out.print(s.Example07_substring(i,j)+" ");

            }
            System.out.println();
        }
    }
}
