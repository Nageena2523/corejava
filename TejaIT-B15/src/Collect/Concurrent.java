package Collect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class Concurrent {
	
	
	public void onMap() {
		Map<Integer, String> map= new ConcurrentHashMap<Integer, String>();
		     map.put(101, "ABC");
		     map.put(102, "xyz");
		     map.put(103, "pqr");
		     for(Entry<Integer, String>entry:map.entrySet()) {
		    	 map.put(107, "RTC");
		    	 map.remove(103);
		    	 System.out.println(entry);
		     }
		     
		    
	}
	
	
	public void onlist() {
		List<Integer> li= new CopyOnWriteArrayList<Integer>();
		            li.add(10);
		            li.add(20);
		            li.add(30);
		            for(Integer i:li) {
		            	if(i==30) {
		            		li.add(60);
		            	}
		            	System.out.println(i);
		            }
		            System.out.println("=========================");
		            for(Integer i:li) {
		            	System.out.println(i);
		            }
	}
	
	public void onSet() {
		Set<Integer>set= new CopyOnWriteArraySet<Integer>();
		           set.add(100);
		           set.add(102);
		           set.add(103);
		           for(Integer i:set) {
		        	   set.add(300);
		        	   System.out.println(i);
		           }
		           System.out.println("------------------------------------------");
		           for(Integer i:set) {
		        	   System.out.println(i);
		           }
	}
	
	public static void main(String[] args) {
		 Concurrent ct= new Concurrent();
		 ct.onMap();
		// ct.onlist();
		// ct.onSet();
		 
		
	}

}
