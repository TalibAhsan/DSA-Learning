package topic02_conditionals;

import java.util.Scanner;

public class Example09_CalculatorSwitch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        char op=sc.next().charAt(0);
        int b=sc.nextInt();
//        if(op=='+') System.out.println(a+b);
//        if(op=='-') System.out.println(a-b);
//        if(op=='*') System.out.println(a*b);
//        if(op=='/') System.out.println(a/b);
        switch (op){
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break;
            case'*':
                System.out.println(a*b);
                break;
            case'/':
                System.out.println(a/b);
                break;

        }
    }
}
