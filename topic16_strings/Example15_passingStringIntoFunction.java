package topic16_strings;

public class Example15_passingStringIntoFunction {
    public static void main(String[] args) {
        String s = "talib";
        System.out.println(s);
        change(s);
        System.out.println(s);

    }
    static void change(String s){
        s = "ahsan";
    }
}
