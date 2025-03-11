package Loop;

import java.util.Scanner;

public class compositenumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("enter n: ");
        int n=sc.nextInt();
        int x=0;
        for (int i = 2; i <=n-1 ; i++) {
            if(n%i==0) {
                System.out.println("composite number");
                x=1;
                break;
            }
        }
        if(x==0) System.out.println("prime number");
    }
}
