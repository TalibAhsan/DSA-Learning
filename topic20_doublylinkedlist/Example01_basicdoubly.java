package topic20_doublylinkedlist;
class dNode {
    int val;
    dNode next;
    dNode prev;
    dNode(int val ){
        this.val = val;
    }
}
class DLL{
    dNode head;
    dNode tail;
    int size;
    void display(){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;


        }
    }
    void insertAtTail(int val){
        dNode temp = new dNode(val);
        if (size==0) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail =temp;
        }
        size++;
    }
    void insertAthead(int val){
        dNode temp = new dNode(val);
        if (size==0) head = tail = temp;
        else{
            temp.next = head;
            head.prev = temp;
            head =temp;
        }
        size++;
    }
}

public class Example01_basicdoubly {
    public static void print(dNode head){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
    }
    public static void printReverse(dNode tail){
        dNode temp = tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.prev;
        }
    }
    public static void display(dNode node){
        dNode temp = node;
        while(temp.prev!=null){
          // System.out.print(temp.val+" ");
            temp = temp.prev;
        }
        print(temp);

    }
    public static  void main(String [] args){
       DLL list = new DLL();
      // list.display();
       list.insertAtTail(10);
       list.insertAtTail(20);
       list.insertAtTail(30);
       list.display();
        System.out.println();
       list.insertAtTail(50);
       list.display();
        System.out.println(list.size );
        list.insertAthead(60);
        list.display();



    }

}
