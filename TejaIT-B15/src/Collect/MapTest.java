package Collect;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class MapTest {
	
	public void hashMapTest() {
		
           //  key,   value		
		Map< String, String> map= new HashMap<String, String>();
		                     map.put("BHIN123h", "nageena");             // entry
		                     map.put("ABN134h", "subhani");              // map does not allow duplicate keys but  allows duplicate values
		                     map.put("ACGI", "tasleema");                // it allows null key
		                     map.put("ADFI", "tazzu");
		                     map.put("ACGI", "tasleem");
		                     map.put(null, "choti");
		                     map.put("abcd", "nageena");
		                     map.put("NBME", null);
		                     
		                     for(Entry<String, String> entry:map.entrySet()) {
		                    	 System.out.println(entry);
		                     }
	}
	public void LinkedHashMapTest() {
		
		// insertion order
		Map< String, String> map= new LinkedHashMap <String,String>();
        map.put("BHIN123h", "nageena");            
        map.put("ABN134h", "subhani");              
        map.put("ACGI", "tasleema");            
        map.put("ADFI", "tazzu");
        map.put("ACGI", "tasleem");
        map.put(null, "choti");
        map.put("abcd", "nageena");   
        map.put("NBME", null);
        
        for(Entry<String, String> entry:map.entrySet()) {
       	 System.out.println(entry);
        }
		
		
	}
	public void treeMapTest() {
		//sorting order
		Map< String, String> map= new TreeMap<String, String>() ;
        map.put("BHIN123h", "nageena");            
        map.put("ABN134h", "subhani");              
        map.put("ACGI", "tasleema");            
        map.put("ADFI", "tazzu");
        map.put("ACGI", "tasleem");
        //map.put(null, "choti");            in tree map null key does not accept i will occures null pointer exception
        map.put("abcd", "nageena");
        map.put("NBME", null);
        
        for(Entry<String, String> entry:map.entrySet()) {
       	 System.out.println(entry);
        }

		
	}
	public void HashTableTest() {
		Hashtable<String, Integer>ht= new Hashtable<String, Integer>();
		                         ht.put("ABC", 101);
		                         ht.put("CDF", 102);
		                         ht.put("bht", 103);
		                         ht.put("sgh", 104);
		                        // ht.put("ABC", 106);   // duplicate keys ovverride
		                        // ht.put("fgh", 101);   
		                        // ht.put(null, 105);   // hashtable map does not allow null key
		                         //ht.put("rsd",null);     // hashtable map does not allow null value
		                         for(Entry<String, Integer> entry:ht.entrySet()) {
		                        	 System.out.println(entry);
		                         }
	}
	public static void main(String[] args) {
		MapTest mt= new MapTest();
		//mt.hashMapTest();
		//mt.LinkedHashMapTest();
	    // mt.treeMapTest();
	     mt.HashTableTest();
		
	}

}

