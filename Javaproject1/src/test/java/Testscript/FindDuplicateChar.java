package Testscript;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class FindDuplicateChar {

	@Test
	public void test() {
		String s="my name is rupali";
		HashMap<Character,Integer> map=new HashMap<Character, Integer>();
		for(char ch:s.toCharArray()) {
			map.put(ch,map.getOrDefault(ch,0)+1);
		}
		for(Entry<Character,Integer> set:map.entrySet()) {
			if(set.getValue()>1) {
				System.out.print(set.getKey()+" ");

			}
		}
	}
	
	@Test
	public void sumOfArrayTest() {
		int[]a= {1,2,3,4};
		int[]b={4,3,2,1,3,5,6,2};
		int max=Math.max(a.length,b.length);
		int[]sum=new int[max];
		for(int i=0;i<max;i++) {
			if(i<a.length) {
				sum[i]+=a[i];
			}if(i<b.length) {
				sum[i]+=b[i];
			}
		}
		System.out.println(Arrays.toString(sum));
	}
}
