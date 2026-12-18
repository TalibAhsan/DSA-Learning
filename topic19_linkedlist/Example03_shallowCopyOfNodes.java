package topic19_linkedlist;

public class Example03_shallowCopyOfNodes {
    public static void main(String[] args) {
        Node a = new Node(100);
    //    Node temp = a; //shallow copy
        Node temp = new Node(100);//deep coopy
        System.out.println(a.val);
        System.out.println(temp.val);


    }
}





