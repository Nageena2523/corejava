package Collect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TataProducts implements Comparable<TataProducts>{
	int id;
	String name;
	double price;
	public TataProducts(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		
	}


	public int compareTo(TataProducts o) {
		
		//return this.id-o.id;
		//return (int) (this.price-o.price);
		return this.name.compareTo(o.name);
	
		
	
	}
	
	

	
		
	@Override
	public String toString() {
		return "TataProducts [id=" + id + ", name=" + name + ", price=" + price + "]";
	}


	public static void main(String[] args) {
		TataProducts t1= new TataProducts (101,"Tcs",13.5);
		TataProducts t2= new TataProducts (103,"Tanishqu",18.5);
		TataProducts t3= new TataProducts (102,"Tata water",25.5);
		TataProducts t4= new TataProducts (105,"Tata salt",119.5);
		TataProducts t5= new TataProducts (106,"Titan",17.5);
		List<TataProducts> list= new ArrayList<TataProducts>();
		                   list.add(t1);
		                   list.add(t2);
		                   list.add(t3);
		                   list.add(t4);
		                   list.add(t5);
		                   Collections.sort(list);
		                   for(TataProducts li :list) {
		                	   System.out.println(li);
	}


	
	}

}
