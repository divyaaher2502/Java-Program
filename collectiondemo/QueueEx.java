package com.collectiondemo;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Collections;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.ArrayDeque;

public class QueueEx {

//	    public static void main(String[] args) {
//
//	        Queue<Integer> pq = new PriorityQueue<>();
//
//	        pq.add(40);
//	        pq.add(10);                    //min heap
//	        pq.add(30);
//	        pq.add(20);
//
//	        System.out.println("PriorityQueue elements:");
//	        while (!pq.isEmpty()) {
//	            System.out.print(pq.poll() + " ");
//	        }
	
	
	
//-----------------------------------------------------------------------------------
	
//	    public static void main(String[] args) {
//
//	        PriorityQueue<Integer> pq =
//	                new PriorityQueue<>(Collections.reverseOrder());
//
//	        pq.add(40);
//	        pq.add(10);                         //max heap
//	        pq.add(30);
//	        pq.add(20);
//
//	        while (!pq.isEmpty()) {
//	            System.out.print(pq.poll() + " ");
//	        }
//	    }
//	}

//------------------------------------------------------------------------------------    
	


//    public static void main(String[] args) {
//
//        Queue<Integer> dq = new ArrayDeque<>();
//
//        dq.offer(10);
//        dq.offer(20);                               //FIFO
//        dq.offer(30);
//
//        System.out.println(dq.poll()); // 10
//        System.out.println(dq.peek()); // 20
//    }
//}

//-------------------------------------------------------------------------------------


//	    public static void main(String[] args) {
//
//	        Deque<Integer> stack = new ArrayDeque<>();
//
//	        stack.push(10);
//	        stack.push(20);
//	        stack.push(30);                                   //stack
//
//	        System.out.println(stack.pop()); // 30
//	        System.out.println(stack.peek()); // 20
//	    }
//	}

//-----------------------------------------------------------------------------------------


    public static void main(String[] args) {

        Deque<String> dq = new ArrayDeque<>();

        dq.addFirst("A");
        dq.addLast("B");                     //double ended queue
        dq.addLast("C");

        System.out.println(dq.removeFirst()); // A
        System.out.println(dq.removeLast());  // C
    }
}

