package topic16_strings;

public class Example17_StringbuilderFunction {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("talib");
        StringBuilder tb = new StringBuilder("ahsan");
        System.out.println(sb.compareTo(tb));
        System.out.println(sb.reverse());
    }
}
