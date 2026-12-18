package topic16_strings;

public class Example13_DeletandInsert {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("talib");
        System.out.println(sb);
        sb.deleteCharAt(3);
        System.out.println(sb);
        sb.append("ahsan" );
        System.out.println(sb);
        sb.deleteCharAt(5);
        System.out.println(sb);
        sb.delete(2,6);
        System.out.println(sb); //taan
        sb.insert(0,"b");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
    }
}
