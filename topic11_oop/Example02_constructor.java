package topic11_oop;

public class Example02_constructor {
    public static void main(String[] args) {
        complex num1=new complex(2);
        complex num2=new complex(4,5);
        num1.call();
        num2.call();
    }
}

class complex{
    int a,b;

    public complex(int real){
        a=real;
        b=12;
    }

    public complex(int real, int imaginary) {
        a=real;
        b=imaginary;
    }

    void call(){
        System.out.println(a+" "+b+"i");
    }
}