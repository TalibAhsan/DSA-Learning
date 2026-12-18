public class Example17_string_palindrome {
    public static void main(String[] args) {
        String s = "madae";
        int i = 0;
        System.out.println(palindr(i,s));
    }
    static boolean palindr(int i,String s){
        if(i>=s.length()/2){
            return true;
        }
        if(s.charAt(i)!=s.charAt(s.length()-i-1)){
            return false;
        }
        return palindr(i+1,s);
    }
    
}
