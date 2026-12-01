package SDE1;

import java.util.PriorityQueue;

public class MinHeapPriority {

    public static void main(String[] args) {

        int[] arr = {82, 5, 25, 90, 1, 9};

        PriorityQueue<Integer> pq = new PriorityQueue<>(); // Collections.reverseOrder() for max heap

        for (int x : arr){
            pq.add(x);
        }

        while(pq.size() > 1){
            int a = pq.poll();
            int b = pq.poll();
            pq.add(Math.abs(a-b));

        }
        System.out.println(pq);
    }
}
