package topic18_recursion;

public class Example15_stringTraversal {
    public static void skip(int i, String s, String ans) {
        // Base case: if we've processed all characters
        if (i == s.length()) {
            System.out.println(ans);
            return;
        }

        // If the current character is not 'a', add it to the answer
        if (s.charAt(i) !='a') ans += s.charAt(i);
        // Recur for the next character
        skip(i + 1, s, ans);
    }

    public static void main(String[] args) {
        String s = "TAlIB";
        skip(0, s, "");
    }
}



