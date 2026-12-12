package Day24;

import java.util.LinkedList;
import java.util.Queue;

public class JavaFrameWork {

    // Implementation of a queue

    public static void main (String[] args){
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.offer(40);
        System.out.println(q);
        System.out.println("Removing: " + q.poll());
        System.out.println(q);
        System.out.println("Peeking: "+ q.peek());
    }



}
