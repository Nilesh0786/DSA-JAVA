package Day24;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueBasics {
    static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        //deafault case for integer less value have high priority.

        pq.offer(40);
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        //maxHeap -> Integers -> high value -> high prioritiy
        Queue<Integer> pqhigh = new PriorityQueue<>((a,b)->b-a);
        System.out.println("********** Max Heap**************");
         pqhigh.offer(40);
        pqhigh.offer(30);
        pqhigh.offer(10);
        pqhigh.offer(20);
        System.out.println(pqhigh);
        System.out.println(pqhigh.poll());
        System.out.println(pqhigh);
        System.out.println(pqhigh.poll());
        System.out.println(pqhigh);
        System.out.println(pqhigh.poll());
    }
}
