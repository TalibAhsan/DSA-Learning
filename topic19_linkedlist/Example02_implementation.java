package topic19_linkedlist;
class sll{
    Node head;
    Node tail;
    int size;
    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head = tail =temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head = tail=temp;
        else{
            temp.next=head;
            head = temp;
        }
        size++;
    }
    void insert(int indx, int val){
        if(indx==0){
            insertAtHead(val);
            return;
        }
        if(indx==size){
            insertAtTail(val);
            return;
        }
        if(indx>size ||indx<size){
            System.out.println("invalid index");
            return;
        }
        Node temp = new Node(val);
        Node x = head;
        for (int i = 0; i <=indx-2 ; i++) {
             x = x.next;
        }
        //insertion
        temp.next = x.next;
        x.next = temp;

    }
    int get(int indx){
        if(indx==size-1) return tail.val;
        if(indx>=size || indx<0){
            System.out.println("invalid index");
            return -1;
        }
        Node temp = head;
        for (int i = 1; i <=indx-1 ; i++) {
            temp =temp.next;

        }
        return temp.val;
    }
    void deletAtHead() {
        if(head==null)
        head = head.next;
        size--;
    }


    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
    }
}

public class Example02_implementation {
    public static void main(String[] args) {
        sll list = new sll();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.insertAtTail(40);
        list.insertAtTail(50);
        //System.out.println(list.size);
       // list.insert(8,100);
        list.display();


       // System.out.println(list.get(2));
        list.deletAtHead();
        list.display();

    }
}
