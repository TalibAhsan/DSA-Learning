package topic21_stack;

import java.util.*;

public class Example11_infix {
    public static void main(String[] args) {
        String str = "9-(5+3)*4/6";
        Stack<Integer> val = new Stack<>();
        Stack<Integer> op = new Stack<>();
        for (int i = 0; i <str.length() ; i++) {
         char  ch = str.charAt(i);
         int ascii = (int)ch;
         if(ascii>=48 && ascii<=57) val.push(ascii-48);
         else if (op.size()==0  || ch=='(' || op.peek()=='(') op.push((int)ch);
         else if (ch==')') {
             int v1 = val.pop();
             int v2 = val.pop();
             while(op.peek()!='('){
                 if(op.peek()=='-')  val.push(v1-v2);
                 if(op.peek()=='+')  val.push(v1+v2);
                 if(op.peek()=='*')  val.push(v1*v2);
                 if(op.peek()=='/')  val.push(v1/v2);

             }

         } else if(op.size()==0) op.push((int) ch);
         else{
             if(ch=='+' || ch=='-'){
                 //work
                 int v1 = val.pop();
                 int v2 = val.pop();
                 if(op.peek()=='-')  val.push(v1-v2);
                 if(op.peek()=='+')  val.push(v1-v2);
                 if(op.peek()=='*')  val.push(v1-v2);
                 if(op.peek()=='/')  val.push(v1-v2);
                 // push
                 op.push((int)ch);

             }
             if(ch=='*' || ch=='/'){
                 if(op.peek()=='*' || op.peek()=='/'){
                     int v2 = val.pop();
                     int v1 = val.pop();
                     if(op.peek()=='*') val.push(v1*v2);
                     if(op.peek()=='/') val.push(v1*v2);
                     op.pop();
                     op.push((int)ch);
                 }
                 else op.push((int)ch);
             }
         }
        }
        while(val.size()>1){
            int v2 = val.pop();
            int v1 = val.pop();
            if(op.peek()=='-')  val.push(v1-v2);
            if(op.peek()=='+')  val.push(v1+v2);
            if(op.peek()=='*')  val.push(v1*v2);
            if(op.peek()=='/')  val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
        System.out.println(str);
    }

}
