package Arrays;

import org.testng.annotations.Test;

public class Array1 {

	@Test
	public void sumOfIntegerTest() {
		int[]arr= {2,3,5,4};
		int sum=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			sum=sum+arr[i];
			
		}
		System.out.println(sum);
		}

 @Test
 public void minIntArrayTest() {
	int[]arr= {80,20,30,40};
	int min=arr[0];
	for(int i=0;i<=arr.length-1;i++) 
	{
		if(arr[i]<min) {
			min=arr[i];
		}
	}
	System.out.println(min);
	
}
 @Test
 public void maxIntArrayTest() {
	 int[]arr= {10,20,30,5};
	 int max=arr[0];
	 for(int i=0;i<arr.length;i++)
	 {
		 if(arr[i]>max)
		 {
			 max=arr[i];
		 }
	 }
	 System.out.println(max);
 }
 
 @Test
 public void secMinEleArrayTest() {
	 int[]arr= {20,30,40,50};
	 int min=Integer.MAX_VALUE;
	 int secmin=Integer.MAX_VALUE;
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]<min) {
			 secmin=min;
			 min=arr[i];
		 }
		 else if(arr[i]<secmin && arr[i]!=min){
	        secmin=arr[i]; 
		 }
	 }
	 System.out.println(secmin); 
 }
 
 @Test
 public void secMaxEleArrayTest() {
	 int[]arr= {10,20,40,80};
	 for(int i=0;i<arr.length-1;i++) {
		 for(int j=0;j<arr.length-1-i;j++) {
			 if(arr[j]>arr[j+1]) {
				 int temp=arr[j];
				 arr[j]=arr[j+1];
				 arr[j+1]=temp;
			 }
		 }
	  }
	 System.out.println(arr[arr.length-1]);
 }
 
 @Test
 public void avgNumTest() {
	 int[]arr= {10,20,30};
	 int sum=0;
	 for(int i=0;i<arr.length;i++) {
		 sum=sum+arr[i];
	 }
	 int avarge=sum/arr.length;
	 System.out.println(avarge);
 }
 
 @Test
 public void evenIndexSumTest() {
	 int[]arr= {12,33,44,55};
	 int sum=0;
	 for(int i=0;i<=arr.length-1;i++) {
		 if(i%2==0) {
			 sum=sum+arr[i];
		 }
		}
	 System.out.println(sum);
 }
 
 @Test
 public void oddIndexSumTest() {
	 int[]arr= {12,33,44,55};
	 int sum=0;
	 for(int i=0;i<=arr.length-1;i++) {
		 if(i%2==1) {
			 sum=sum+arr[i];
		 }
		}
	 System.out.println(sum);
 }
 @Test
 public void minValueFindEvenIndexArrayTest() {
	 int[]arr={12, 5, 8, 9, 3, 15, 7};
	 int min=arr[0];
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]<min) {
			 min=arr[i];
		 }
		 
	 }
	 System.out.println(min);
 }
 
 @Test
 public void maxValueFindOddIndexArrayTest() {
	 int[]arr={12, 5, 8, 9, 3, 15, 7};
	 int max=arr[0];
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]>max) {
			 max=arr[i];
		 }
		 
	 }
	 System.out.println(max);
 }
}