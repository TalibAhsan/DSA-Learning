package topic21_stack;

import java.util.Stack;

public class Example05_reverseStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.print(st);
        System.out.println();
        Stack<Integer> rt = new Stack<>();
        while(st.size()>0){
            rt.push(st.pop());
        }
        System.out.print(rt);
        System.out.println();
        Stack<Integer> qt = new Stack<>();
        while(rt.size()>0){
            qt.push(rt.pop());
        }
        System.out.print(qt);
        System.out.println();
        while(qt.size()>0){
            st.push(qt.pop());
        }
        System.out.print(st);
    }
}
