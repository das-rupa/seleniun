package Arrays;

import org.testng.annotations.Test;

public class Array2 {

	@Test
	public void avgValueFromEvenIndexTest() {
		int[]arr= {10,20,30,40,50};
		int sum=0;
		int count=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			count++;
			
		}
		double avarage=(double)sum/count;
		//to get the decimal result we typecast sum to double
		System.out.println(avarage);
	}
	
	@Test
	public void avgValueFromOddIndexTest() {
		int[]arr= {10,20,30,40,50,60};
		int sum=0;
		int count=0;
		for(int i=1;i<arr.length;i++) {
			sum+=arr[i];
			count++;
		}
		double avarage=(double)sum/count;
		System.out.println(avarage);
	}
	
	@Test
	public void sumOfFirstHalfOfAllEleTest() {
		int[]arr= {10,20,30,30,30,20};
		int sum=0;
		//length 6 div by index 2
		//First iteration: i = 0 → sum = 0 + arr[0] = 10
		for(int i=0;i<arr.length/2;i++) {
			sum+=arr[i];
			//keeps adding each element in the first half to sum
		}
		System.out.println(sum);
	}
	
	@Test
	public void sumOfSecHalfOfAllEleTest() {
		int[]arr= {10,20,30,30,30,20};
		int sum=0;
		//sec half starts at index 3
		for(int i=arr.length/2;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println(sum);
	}
	
	@Test
	public void minValueFindFromFirstHalfTest() {
		int[]arr= {90,20,30,40,5};
		int min=arr[0];
		for(int i=0;i<arr.length/2;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(min);
	}
	
	@Test
	public void minValueFindFromSecHalfTest() {
		int[]arr= {10,20,3,4,98,2};
		int min=arr[0];
		for(int i=arr.length/2;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(min);
	}
	
	@Test
	public void maxValueFindFromFstHalfTest() {
		int[]arr= {10,100,90,32,78,90};
		int max=arr[0];
		for(int i=0;i<arr.length/2;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(max);
	}
	
	@Test
	public void maxValueFindFromSecHalfTest() {
		int[]arr= {10,98,32,87,32,300};
		int max=arr[0];
		for(int i=arr.length/2;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(max);
	}
	
	@Test
	public void avgValueOfFstHalfTest() {
		int[]arr= {10,20,30,30,35,40};
		int sum=0;
		int count=0;
		for(int i=0;i<arr.length/2;i++) {
			sum+=arr[i];
			count++;
		}
		double avg=sum/count;
		System.out.println(avg);
	}
	
	@Test
	public void avgValueOfSecHalfTest() {
		int[]arr= {10,30,50,32,75,34};
		int sum=0;
		int count=0;
		for(int i=arr.length/2;i<arr.length;i++) {
			sum+=arr[i];
			count++;
		}
		double avg=sum/count;
		System.out.println(avg);
		
	}

}
