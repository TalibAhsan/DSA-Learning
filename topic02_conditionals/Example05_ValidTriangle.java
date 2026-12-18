package topic02_conditionals;

import java.util.Scanner;
public class Example05_ValidTriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first side : ");
        int a =sc.nextInt();
        System.out.println("enter a second side : ");
        int b =sc.nextInt();
        System.out.println("enter a third side : ");
        int c=sc.nextInt();
        if(a+b>c && b+c>a && c+a>b) System.out.println("valid triangle");
        else System.out.println("not valid");
    }
}
