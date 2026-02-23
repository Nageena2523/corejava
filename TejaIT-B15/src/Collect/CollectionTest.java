package Collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionTest {
	public static void main(String[] args) {
		List<Integer>List= new ArrayList<Integer>();
		List.add(40);
		List.add(30);
		List.add(20);
		List.add(10);
		Collections.sort(List);
		Collections.reverse(List);
		for(Integer i:List) {
			System.out.println(i);
		}
		
		Object[] objArr= List.toArray();
		List<Object> objList=Arrays.asList(objArr);
		
		
		Map<Integer, String> map= new HashMap<Integer, String>();
		Map<Integer, String> syncMap =Collections.synchronizedMap(map);
		
		List<Integer> syncList=Collections.synchronizedList(List);
		
		Set<Integer>set= new HashSet<Integer>();
		Set<Integer> syncset=Collections.synchronizedSet(set);
		List<Integer> unmodifyList=Collections.unmodifiableList(List);
		
			
	
	}

}
