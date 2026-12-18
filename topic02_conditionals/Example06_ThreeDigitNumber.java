package topic02_conditionals;
import java.util.Scanner;
public class Example06_ThreeDigitNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number : ");
        int n=sc.nextInt();
        if(n>99 && 1000>n) System.out.println("3 digit number");
        else System.out.println("not 3 digit number");

    }
}
