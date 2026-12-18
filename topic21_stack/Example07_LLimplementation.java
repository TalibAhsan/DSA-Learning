package topic21_stack;

public class Example07_LLimplementation {
    public static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }
        public static class LLstack{
          private  Node head = null;
             private int size = 0;
            void push(int x){
                Node temp = new Node(x);
                temp.next = head;
                head = temp;
                size++;
            }
            int pop(){
                if(head==null){
                    System.out.println("stack is empty");
                    return -1;
                }
                int x = head.val;
                head = head.next;
                return x;
            }
            int peek(){
                if(head==null){
                    System.out.println("stack is empty");
                    return -1;
                }
                return head.val;

            }
            void  displayrec(Node h){
                if(h==null) return;
                displayrec(h.next);
                System.out.print(h.val+" ");
            }
            void display(){
                displayrec(head);
                System.out.println();
            }
            void displayrec(){
                Node temp = head;
                while(temp!=null){
                    System.out.print(temp.val+" ");
                    temp = temp.next;
                }
                System.out.println();

            }
            int size(){
                return size;
            }
    }
    public static void main(String[] args) {
        LLstack st = new LLstack();
        st.push(4);
        st.display(); //4
        st.push(5);
        st.display(); //4 5
        st.push(1);
        st.display();// 4 5 1
        System.out.println(st.size());
        st.pop();//3
        st.display();
        System.out.println(st.size());//4 5
        st.push(7);
        st.push(8);

    }
}
