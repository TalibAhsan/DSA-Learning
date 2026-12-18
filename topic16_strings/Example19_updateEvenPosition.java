package topic16_strings;

public class Example19_updateEvenPosition {
    public static void main(String[] args) {
       String s = "talib ahsan";
       String t = "";
        for (int i = 0; i <s.length() ; i++) {
            if(i%2==0){
                t += 'a';
            }
            else {
                t += s.charAt(i);
            }

        }
        System.out.println(t);
}
    }
