package topic02_conditionals;
import java.sql.SQLOutput;
import java.util.IllegalFormatCodePointException;
import java.util.Scanner;
public class Example08_ProfitLoss {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter cost price :");
        int Cp= sc.nextInt();
        System.out.println("enter selling price :" );
        int sp=sc.nextInt();
        if(sp>Cp) System.out.println("profit is :" + (sp-Cp));
        if(Cp>sp) System.out.println("loss is"+ (Cp-sp));
        if(sp==Cp) System.out.println("no profit no loss");



    }
}
