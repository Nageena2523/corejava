package Collect;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	
	public void hashset() {
		
		Set<Integer > set= new HashSet<Integer>();
		               set.add(10);
		               set.add(20);
		               set.add(30);
		               set.add(40);
		               set.add(null);
		               set.add(10);
		               
		               
		               for(Integer i:set) {
		            	   System.out.println(i);
		              }
	}
	
	public void linkedhashset() {
		Set<Integer > set= new LinkedHashSet<Integer>();   // insertion order// null value allow// does not allow duplicates
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(null);
        set.add(10);
        
        
        for(Integer i:set) {
     	   System.out.println(i);
        }
		
	}
	public void treeset() {
		Set<Integer > set= new TreeSet<Integer>();   
        set.add(10);
        set.add(60);
        set.add(30);
        set.add(40);
       // set.add(null);      null pointer exception     //sorting order  // decenting order //does not allow duplicates
        set.add(10);
        
        
        for(Integer i:set) {
     	   System.out.println(i);
        }
		
	}
	
	public static void main(String[] args) {
		SetTest st= new SetTest();
		//st.hashset();
		//st.linkedhashset();
		st.treeset();
		
	}

}
