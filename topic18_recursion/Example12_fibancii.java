public class Example12_fibancii {
    public static void main(String[] args) {
        int n = 3
        ;
    System.out.println(fibo(n));
        
    }
    static int fibo(int n){
        if(n<=1) return n;
        int last = fibo(n-1);
        int slast = fibo(n-2);
        return last + slast;
    }
    
}
