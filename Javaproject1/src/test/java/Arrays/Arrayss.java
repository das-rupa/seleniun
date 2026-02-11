package Arrays;

import java.util.Arrays;

import org.testng.annotations.Test;

public class Arrayss {

	@Test
	public void arrRevOrderTest() {
		int[]arr= {10,20,30,40,30};
		for(int i=arr.length-1;i>=0;i--) {  //arr.length-1 gives the last index
			System.out.println(arr[i]+" ");
	}
}
	@Test
	public void readFstHalfInRevTest() {
		int[]arr= {10,30,20,32,89,55};
		
		for(int i=arr.length/2-1;i>=0;i--) {
			System.out.println(arr[i]);
			
			
		}
	}
	@Test
	public void readSecHalfInRevTest() {
		int[]arr= {10,20,30,40,50,23};
		for(int i=arr.length-1;i>=3;i--) {
			System.out.println(arr[i]);
		}
	}
	
	@Test
	public void readEvenIndexTest() {
		int[]arr= {10,20,30,40};
		for(int i=0;i<arr.length-1;i++) {
			if(i%2==0) {
				System.out.println(arr[i]);
			}
		}
	}
	
	@Test
	public void readEvenIndexTnRevTest() {
		int[]arr= {10,20,30,40,50};
		for(int i=arr.length-1;i>=0;i--) {
			if(i%2==0) {
				System.out.println(arr[i]);
			}
		}
	}
	@Test
	public void readOddIndexTest() {
		int[]arr= {10,20,30,40};
		for(int i=0;i<=arr.length-1;i++) {
			if(i%2==1) {
				System.out.println(arr[i]);
			}
		}
	}
	
	@Test
	public void readOddIndexInRevTest() {
		int[]arr= {10,20,30,40,50};
		for(int i=arr.length-1;i>=0;i--) {
			if(i%2==1) {
				System.out.println(arr[i]);
			}
		}
	}
	
	@Test
	public void findIndexOfSpecEleTest() {
		int[]arr= {10,20,30,47,59};
		int target=47;
		boolean gotelement=false;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]==target) {
				System.out.println("element" + target + "at index of" + i);
				gotelement=true;
				break;
			}
		}
		if(!gotelement) {
			System.out.println("element" + target + "is not found");
		}
	}
	
	@Test
	public void swapTwoEleOfIndex() {
		int[]arr= {10,20,30,50};
	   int eletemp=arr[arr.length-1];
	   arr[arr.length-1]=arr[0];
	   arr[0]=eletemp;
	   System.out.println(Arrays.toString(arr));
	   
	   
	}
	
	@Test
	public void revEleInArray() {
		int[]arr= {10,20,30,40};
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
		}
	}
}
