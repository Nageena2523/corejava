package Collect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class failsafeTest {
	public void onMap() {
		Map<Integer, String > map=new ConcurrentHashMap<Integer, String>();
		map.put(101, "kBH");
		map.put(102, "KFC");
		map.put(103, "pizza");
		for(Entry<Integer, String>entry:map.entrySet()) {
			if(entry.getKey()==103) {
				map.put(108, "Burger");
				map.remove(103);
				
			}
			System.out.println(entry);
		}
		System.out.println("============");
		for(Entry<Integer, String>entry:map.entrySet()) {
			System.out.println(entry);
		}
	}
	public void onList() {
		List<Integer> li= new CopyOnWriteArrayList<Integer>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		for(Integer i:li) {
			if(i==20) {
				li.add(50);
				
				
			}
			System.out.println(i);
		}
		System.out.println("----------------------------");
		for(Integer i:li) {
		
			System.out.println(i);
		}
	}
	public void onSet() {
		Set<Integer>set= new CopyOnWriteArraySet<Integer>();
		         set.add(10);
		         set.add(20);
		         set.add(30);
		         set.add(40);
		         for(Integer i:set) {
		        	 if(i==10) {
		        		 set.add(60);
		        	 }
		        	 System.out.println(i);
		         }
		         System.out.println("____________________________");
		         for (Integer i:set) {
		        	 System.out.println(i);
		         }
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		 failsafeTest ft= new  failsafeTest();
		 ft.onMap();
		 //ft.onList();
		  // ft.onSet();
	}

}
