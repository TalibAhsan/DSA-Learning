package topic16_strings;

import java.util.Scanner;

public class Example21_frequencyarrasy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sb = sc.next();
        int[] freq = new int[26];
        for (int i = 0; i <sb.length() ;  i++) {
            char ch = sb.charAt(i);
            int idx = (int)ch -97;
            freq[idx]++;
        }
        int maxfreq = -1;
        for (int i = 0; i <freq.length ; i++) {
            maxfreq = Math.max(maxfreq,freq[i]);
        }
        for (int i = 0; i <freq.length ; i++) {
            if(freq[i]==maxfreq){
                char ch = (char)(i+97);
                System.out.println(ch+" ");
            }

        }
    }
}
