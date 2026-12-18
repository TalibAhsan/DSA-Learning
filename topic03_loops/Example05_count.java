package topic03_loops;

import java.util.Scanner;

public class Example05_count {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number : ");
        int n=sc.nextInt();
        int Example05_count=0;
        while(n!=0){
            n/=10;
            Example05_count++;

        }
        System.out.println(Example05_count);
    }
}
