package Day24;

import java.util.ArrayList;

import java.util.ArrayDeque;
import java.util.Deque;


public class ArrayDequeue {
    public  static void main(String[] args) {


        Deque<Integer> q = new ArrayDeque<>();
        q.offer(10);
        q.offerFirst(5);
        q.offerLast(50);
        System.out.println(q);
        q.pollLast();
        System.out.println(q);
        q.pollFirst();
        System.out.println(q);
        System.out.println(q.peek());



    }
}
