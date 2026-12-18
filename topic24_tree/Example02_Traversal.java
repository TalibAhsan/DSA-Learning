package topic24_tree;
import java.util.*;
import java.util.LinkedList;

public class Example02_Traversal {
    public  static class pair{
        Node node ;
        int level;
        pair(Node node, int level){
            this.node = node ;
            this.level = level;
        }
    }
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node a = new Node(1);
        Node b = new Node(2);
        Node c  = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = g; c.left = f;
        //display(a);
        System.out.println("preorder:");
        preorder(a);
        System.out.println();
        System.out.println("inorder:");
        inorder(a);
        System.out.println();
        System.out.println("postorder:");
        postorder(a);
        System.out.println();
      //  System.out.print("level order : ");
        //levelorder(a);
       // System.out.print("enter n:");
      //  n = sc.nextInt();
        // DFS method
        for (int x = 0; x <=3 ; x++) {
            n = x;
            nThlevel(a,0);
            System.out.println();
        }
    }
    private static void nThlevel(Node root,int level){
        if(root==null) return;
        if(level==n) System.out.print(root.val+" ");
        nThlevel(root.left,level+1);
        nThlevel(root.right,level+1);
    }
    private static void levelorder(Node root){
        int prevlevel = 0;
        Queue<pair> q = new LinkedList<>();
        if(root!=null) q.add(new pair(root,0));
        while(q.size()>0){
            pair front = q.remove();
            Node temp = front.node;
            int lvl = front.level;
            if(lvl!=prevlevel){
                System.out.println();
                prevlevel++;
            }
            System.out.print(temp.val+" ");
            if(temp.left!=null) q.add(new pair(temp.left,lvl+1));
            if(temp.right!=null) q.add(new pair(temp.right,lvl+1));
        }
        System.out.println();
    }
    public static void preorder(Node root){
        if(root==null) return ;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void postorder(Node root){
        if(root==null) return ;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }

    public static void display(Node root){
        if(root==null) return ;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}
