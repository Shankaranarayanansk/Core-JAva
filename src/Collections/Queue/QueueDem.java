package Collections.Queue;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

public class QueueDem {
   public static void main(String[] args) {
       PriorityQueue <Integer> arr = new  PriorityQueue<>();
       arr.offer(12);
       arr.offer(13);
       arr.offer(10);//LIFO
       arr.offer(14);
       System.out.println(arr);
     
       ArrayDeque<Integer> arr2 = new ArrayDeque<>();
       arr2.push(34);
       arr2.offer(23);
       arr2.add(35);//FIFO
       arr2.poll(); 
       System.out.println(arr2);
   }
}
