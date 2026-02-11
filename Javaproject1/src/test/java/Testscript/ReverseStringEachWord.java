package Testscript;

import java.util.ArrayList;
import java.util.TreeSet;

import org.testng.annotations.Test;

public class ReverseStringEachWord {

	@Test
	public void sortArrayTest() {
		int[]arr= {10,2,9,1,20};
		TreeSet<Integer> t=new TreeSet<Integer>();
		for(int num:arr) {
			t.add(num);
		}
		System.out.println(t);
	}
}
