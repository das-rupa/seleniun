package primenumberPkg;

import java.util.Arrays;

import org.testng.annotations.Test;

public class primeScriipt {
    @Test
    public void prime() {
    	int num=1;
    	if(num<=1) {
    		System.out.println(num+"is not a prime");
    		return;
    		
    	}
    	boolean flag=true;
    	for(int i=2;i<=num-1;i++) {
    		if(num%i==0) {
    			flag=false;
    			break;
    		}
    	}
    	if(flag==true) {
    		System.out.println(num+"is prime num");
    	}
    	else {
    		System.out.println(num+"is not a prime no");
    		
    }
    }
    
    @Test
    public void righttRotationS() {
    	int[]arr= {10,20,30,40};
    	
    	for(int i=1;i<5;i++) {
    		int temp=arr[arr.length-1];
    		for(int j=arr.length-1;j>0;j--) {
    			arr[j]=arr[j-1];
    		}
    	
    	arr[0]=temp;
    	System.out.println(Arrays.toString(arr));
    }
}
    @Test
    public void rightRotation() {
    	int[]arr= {1,2,3,2,3};
    	int num=1;
    	for(int i=0;i<num;i++) {
    		int temp=arr[arr.length-1];
    		for(int j=arr.length-1;j>0;j--) {
    			arr[j]=arr[j-1];
    		}
    		arr[0]=temp;
    		System.out.println(Arrays.toString(arr));
    	}
    }
    @Test
    public void patternTestt() {
    	 int num=1;
         for(int row=1;row<=4;row++){
             for(int space=4-row;space>0;space--){
                 System.out.print(" ");
             }
             //meaning it raises a number to another number or calculate the power
             int count=(int)Math.pow(2,row-1);
             if(row==4) count=6;
             for(int i=1;i<=count;i++){
                 System.out.print(num+" ");
                 num++;
             }
            System.out.println(); 
         }
    }
    
    @Test
    public void FindOddEvenNum() {
    	 int[]arr={1,2,3,4,5,6,7};
         System.out.print("evennumbers: ");
         for(int num:arr){
             if(num%2==0){
                 System.out.print(num+" ");
             }
         }
         System.out.println();
         System.out.print("oddnumbers: ");
         for(int num:arr){
             if(num%2==1){
                 System.out.print(num+" ");
    }
}
    }
}


