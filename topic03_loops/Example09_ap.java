package topic03_loops;

import java.util.Scanner;

public class Example09_ap {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n: ");
        int n=sc.nextInt();
        for(int i=1;i<=2*n-1;i+=2){
            System.out.println(i);
        }

    }

}
