
import java.util.Scanner;

public class Example16_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("emter Example16_string num");
        String s = sc.next();
        int hash[]  = new int[26];
        for (int i = 0; i <s.length(); i++) {
            hash[s.charAt(i)-'a']++;
            
        }
        System.out.println("enter the freq");
        int q = sc.nextInt();
        while(q-->0){
            char c = sc.next().charAt(0);
            System.out.println(hash[c-'a']);

        }





        

    }
    
}
