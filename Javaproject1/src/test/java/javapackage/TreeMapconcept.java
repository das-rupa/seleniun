package javapackage;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapconcept {

	public static void main(String[] args) {
		
		//TreeMap<Integer,Integer> map=new TreeMap<Integer,Integer>();
		Map map=new Hashtable();
		map.put(4,12);
		map.put(3,22);
		map.put(1,55);
		map.put(2,99);
		
		System.out.println(map);
		
		
	}
}


