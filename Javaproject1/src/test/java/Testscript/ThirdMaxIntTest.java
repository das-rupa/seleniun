package Testscript;

import org.testng.annotations.Test;

public class ThirdMaxIntTest {

	@Test
	public void test() {
		int[]arr= {20,10,30,40,50};
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println(arr[arr.length-3]);
	}
}
