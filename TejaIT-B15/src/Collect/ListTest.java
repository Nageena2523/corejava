package Collect;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class ListTest {
	
	public void ArrayListTest() {
		//   <> generic
		// <E> element type        -use only classes
		// type --Integer, String, Double, Boolean, Empyoyee, Customer
		
		
		ArrayList<Integer> al= new ArrayList<Integer>();     //ArrayList<Integer> al= new ArrayList<Integer>();            
		                   al.add(10);
		                   al.add(20);
		                   al.add(30);
		                   al.add(40);
		                   al.add(50);
		                   al.add(2, 25);                    
		                  al.remove(0);
		                  System.out.println(al.get(3));
		                  System.out.println("______________________");
		                   for(int i=0;i<al.size();i++) {
		                	   System.out.println(al.get(i));
		                   }
		                   System.out.println("==============");
		                  for(Integer val:al) {                 
		                	  System.out.println(val);
		                  }
	}
		                  public void LinkedListTest() {
		                	 LinkedList<Integer> li= new LinkedList<Integer>();
		                	                li.add(10);
		                	                li.add(20);
		                	                li.add(30);
		                	                li.add(1, 25);
		                	                for(Integer i:li) {                   
		                	                	System.out.println(i);
		                	                }
		                	 
		                	  
		                  
		
		
	}
		                  public void VectorTest() {
		                	 Vector<String> v= new Vector<String>();
		                	 v.add("nageena");
		                	 v.add("subhani");
		                	 v.add("tasleema");
		                	 for(String str:v) {                              
		                		 System.out.println(str);
		                	 }
		                	 
		                  }
		                  public void StackTest() {
		                	  Stack<String>s= new Stack<String>();
		                	  s.push("nageena");      // for adding elements we can use push method
		                	  s.push("jasmine");
		                	  s.push("tazzu");
		                	  s.push("jani");
		                	  s.pop();         //       for removeing elements we can use pop method
		                	  s.pop();
		                	  s.pop();
		                	  // System.out.println("pop element::"+s.peek());      // to know the which element is remove to use peek method
		                	  System.out.println("---------------------------");
		                	  for(String str:s) {
		                		  System.out.println(str);
		                	  }
		                	  
		                  }
	public static void main(String[] args) {
		ListTest lt= new ListTest();
		//lt.ArrayListTest();
		//lt.LinkedListTest();
		//lt.VectorTest();
		lt.StackTest();
		
		
		
	}

}
