package topic22_queue;
import java .util.*;

public class Example07_Dequeue {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addLast(10);
        dq.addLast(20);
        dq.addLast(30);
        dq.addLast(40);
        dq.addLast(50);
        System.out.println(dq);
        dq.addFirst(80);
        dq.addFirst(90);
        System.out.println(dq);
    }
}
