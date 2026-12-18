package topic16_strings;

public class Example12_Apend {
    public static void main(String[] args) {
        StringBuilder S = new StringBuilder("abd");
        S.append("virat");
        System.out.println(S);
        S.append('t');
        System.out.println(S);
        S.append(10);
        System.out.println(S);
        char [] ch = {'t','b','c'};
        S.append(ch);
        System.out.println(S);
    }
}
