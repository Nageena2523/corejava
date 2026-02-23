package StringHandling;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest {
	public void queuetest() {
		Queue<Integer> q= new LinkedList<>();
		              q.add(10);
		              q.add(20);
		              q.add(30);
		              q.add(40);
		              q.add(50);
		              
		              q.remove();
		              q.remove();
		              
		              for (Integer i:q) {
		            	  System.out.println(i);
		              }
	}
		              public void priorityqueuetest() {
		            	  PriorityQueue<String> pq= new PriorityQueue<>();
		            	  pq.add("aa");
		            	  pq.add("kk");
		            	  pq.add("MM");
		            	  pq.add("cc");
		            	  pq.add("NN");
		            	  
		            	 pq.remove();
		            	  pq.remove();
		            	  for(String s:pq) {
		            		  System.out.println(s);
		            	  }
		              
		              
	}
	public static void main(String[] args) {
		QueueTest Qt= new QueueTest();
		        //  Qt.queuetest();
		           Qt.priorityqueuetest();
	}

}
