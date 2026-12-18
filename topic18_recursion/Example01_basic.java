
import java.util.Scanner;

public class Example01_basic {
    
    public static void main(String[] args) {
        int i = 1;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
      // print(i,n);
       
    }
    static int count = 0;
     static void print(){
        if(count == 5)return;
        System.out.println(count);
        count++;
        print();
            
        }
    
}
 
