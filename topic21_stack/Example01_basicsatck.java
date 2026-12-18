package topic21_stack;
import java.util.Stack;
public class Example01_basicsatck {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        //peek
        System.out.println(st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println(st.size());



    }
}
