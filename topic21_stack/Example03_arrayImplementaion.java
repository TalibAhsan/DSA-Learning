package topic21_stack;

public class Example03_arrayImplementaion {
    public static class Stack{
       private int [] arr = new int[5];
       private int idx = 0;
       void push(int x){
           arr[idx] = x;
           idx++;
       }
       int peek(){
           if(idx==0){
               System.out.print("stack is empty");
               return -1;
           }
           return arr[idx-1];
       }
        int pop(){
            if(idx==0){
                System.out.print("stack is empty");
                return -1;
            }
           int top = arr[idx-1];
            arr[idx-1] =0;
            idx--;
            return top;
        }
        void display(){
            for (int i = 0; i <idx-1 ; i++) {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        int size(){
           return idx;
        }
    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(4);
        st.display(); //4
        st.push(5);
        st.display(); //4 5
        st.push(1);
        st.display();// 4 5 1
        System.out.println(st.size()); //3
        st.display();
        System.out.println(st.size());//4 5
        st.pop();
        st.display();


    }

}
