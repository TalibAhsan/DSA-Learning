package ytJavaOopsMethod;

import java.util.Scanner;

class Algebra{
    int add(int a,int b){
        int ans=a+b;
        return ans;
    }
}
public class Main {
    public static void main(String[] args) {
    Algebra obj=new Algebra();
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();

        System.out.println("sum of input number");
        obj.add(a,b);
    }
}
