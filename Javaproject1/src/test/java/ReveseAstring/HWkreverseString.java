
package ReveseAstring;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HWkreverseString {

	@Test
	public void reversetest() {
		String s = "my name is rupali";
		for (int i = s.length()-1; i >= 0; i--) {
			char ch = s.charAt(i);
			System.out.print(ch);
		}
	}

	@Test
	public void findTheOccerenceOfValue() {
		int[] arr = { 1, 2, 3, 1, 2, 3, 4 };
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int value : arr) {
			map.put(value, map.getOrDefault(value, 0) + 1);
		}
		for (Entry<Integer, Integer> e : map.entrySet()) {
			System.out.println(e.getKey() + " " + e.getValue());

		}
	}

	@Test
	public void removeDuplicateTest() {

		int[] arr = { 2, 3, 1, 2, 3, 4 };
		HashMap<Integer, Integer> set = new HashMap<Integer, Integer>();
		for (int value : arr) {
			set.put(value, set.getOrDefault(value, 0) + 1);
		}
		for (Entry<Integer, Integer> entry : set.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey());
			}
		}
	}

	@Test
	public void fetchThreeTypeOfCharTest() {
		System.out.println("enter a sentences");
		Scanner scan = new Scanner(System.in);
		String input = scan.next();
		scan.close();		
		String alpha = "", number = "", spec = "";
		int x = 0;
		int y = 0;
		int z = 0;
		LinkedHashMap<String,Integer> map = new LinkedHashMap<String, Integer>();
		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if (Character.isAlphabetic(ch)) {
				alpha += ch;
				map.put("alpahbet", ++x);
			} else if (Character.isDigit(ch)) {
				number += ch;
				map.put("digits", ++y);
			} else {
				spec += ch;
				map.put("special", ++z);
			}
		}
		System.out.println(alpha + " " + number + " " + spec);
		System.out.println(map);
	}

	@Test
	public void removeUniqueValueTest() {
		int[] arr = { 1, 2, 3, 1, 2, 3, 4 };
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int value : arr) {
			map.put(value, map.getOrDefault(value, 0) + 1);
		}
		for (Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue()==1) {
				System.out.println(entry.getKey());
			}
		}
	}

	@Test
	public void fetchOccurenceOfEachWordTest() {
      String s="my name is rohan my";
             String[] words = s.split(" ");
             HashMap<String,Integer> map=new HashMap<String, Integer>();
             for(String word:words)
             {
             map.put(word,map.getOrDefault(word,0)+1);
	}
             for(String word:map.keySet()) {
            	System.out.println(word+ ":"+map.get(word)); 
             }
	}
	@Test
	public void fetchDuplicateFromTheSentencee() {
		Scanner scan=new Scanner(System.in);
		System.out.println("enter a sentence");
		String sentence = scan.nextLine();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																		
		scan.close();
		String[] word = sentence.split(" ");
		HashMap<String,Integer> map=new HashMap<String, Integer>();
		for(String words:word)
		{
			map.put(words,map.getOrDefault(words,0)+1);
		}
		//entry-Represents a key-value pair in a map
		//entryset-Returns a set of all entries (key-value pairs) in the map
		for(Map.Entry<String,Integer> entry:map.entrySet())
		{
			if(entry.getValue()>1)
			{
			     System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
	}
		
	}
	@Test
	public void removeUniqueFromaSentence() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a sentence");
		String tence = sc.nextLine();
		sc.close();
		 String[] words = tence.split(" ");
		 HashMap<String,Integer> map1=new HashMap<String, Integer>();
		 for(String word:words)
		 {
			 map1.put(word,map1.getOrDefault(word,0)+1);
		 }
		 for(Map.Entry<String,Integer> entry:map1.entrySet())
		 {
			 if(entry.getValue()==1)
			 {
				 System.out.println(entry.getKey());
			 }
		 }
		
	}
	
	@Test
	public void test1() {
	int[]arr= {1,2,3,4};
	for(int i=0;i<=arr.length-1;i++)
	{
		System.out.println(arr[i]);
	}
	
	}
	
	@Test
	public void revEachWordInSentenceTest() {
		String s="I am Learning Testing";
		String[]words=s.split(" ");
		String result=" ";
		for(String word:words) {
			String reverseWord=" ";
			for(int i=word.length()-1;i>=0;i--) {
				reverseWord+=word.charAt(i);
			}
			result+=reverseWord+" ";
		}
		System.out.println(result.trim());
	}
	
	@Test
	public void occurenceOfEachCharTest() {	
		System.out.println("enter array size");
		  Scanner sc = new Scanner(System.in);

	        // Input size
	        int size = sc.nextInt();

	        int[] arr = new int[size];

	        // Input elements
	        System.out.println("Enter " + size + " numbers:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Count occurrences using nested loops
	        boolean[] visited = new boolean[size];

	        //System.out.println("Number occurrences:");
	        for (int i = 0; i < size; i++) {
	            if (visited[i])
	                continue;

	            int count = 1;
	            for (int j = i + 1; j < size; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                    visited[j] = true; // Mark as counted
	                }
	            }

	            System.out.println(arr[i] + " occurs " + count + " time(s)");
	        }

	        sc.close();
	    }
	}

