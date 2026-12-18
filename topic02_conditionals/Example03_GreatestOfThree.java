package topic02_conditionals;
import java.util.Scanner;
public class Example03_GreatestOfThree {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number :");
        int a=sc.nextInt();
        System.out.println("enter second number :");
        int b= sc.nextInt();
        System.out.println("enter third number :");
        int c=sc.nextInt();
        if(a>b && a>c) System.out.println("a is grater");
        if (b>a && b>c) System.out.println("b is grater");
        if(c>a && c>b) System.out.println("c is grater");

    }
}
