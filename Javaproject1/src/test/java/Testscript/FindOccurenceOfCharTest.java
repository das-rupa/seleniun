package Testscript;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class FindOccurenceOfCharTest {

	@Test
	public void test() {
		String s="Java is a programming language";
		HashMap<Character,Integer> map=new HashMap<>();
		for(char ch:s.toCharArray()) {
			map.put(ch,map.getOrDefault(ch,0)+1);
		}
		for(Entry<Character, Integer> set:map.entrySet()) {
			if(set.getValue()==1) {
				System.out.print(set.getKey()+" ");
			}
		}
	}
	@Test
	public void desendingOrderTest() {
		int[]a={2,3,4,5,4,3,2};
        int[]b={3,4,3,4,5,6,7};
        int[]merged=new int[a.length+b.length];
        for(int i=0;i<a.length;i++){
            merged[i]=a[i];
        }
        for(int i=0;i<b.length;i++){
            merged[merged.length-1-i]=b[i];
        }
        Arrays.sort(merged);
        for(int i=0;i<merged.length/2;i++){
            int temp=merged[i];
            merged[i]=merged[merged.length-1-i];
            merged[merged.length-1-i]=temp;
        }
        System.out.println(Arrays.toString(merged));
	}
	@Test
	public void asendingOrderTest() {
		 int[]a={1,2,3,3,2,3};
	        int[]b={3,4,5,4,3,2};
	        int[]merged=new int[a.length+b.length];
	        for(int i=0;i<a.length;i++){
	            merged[i]=a[i];
	        }
	        for(int i=0;i<b.length;i++){
	            merged[a.length+i]=b[i];
	        }
	        Arrays.sort(merged);
	        System.out.println(Arrays.toString(merged));
	}
	@Test
	public void printDuplicateTest() {
		 String[]s={"rupa","rupa","niki","niki","sona"};
	        HashMap<String,Integer> map=new HashMap<String,Integer>();
	        for(String value:s){
	            map.put(value,map.getOrDefault(value,0)+1);
	        }
	        for(Entry<String,Integer> set:map.entrySet()){
	            if(set.getValue()==1){
	                System.out.println(set.getKey()+" ");
	            }
	        }
	}
}
