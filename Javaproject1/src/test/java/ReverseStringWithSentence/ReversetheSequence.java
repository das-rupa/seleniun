package ReverseStringWithSentence;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import org.testng.annotations.Test;


public class ReversetheSequence {

	@Test
	public void test() {
		String s="i am a student";
		String[] str=s.split(" ");
		for(int i=str.length-1;i>=0;i--)
		{
			System.out.println(str[i]+" ");
		}
	}
	@Test
	public void firstLetterToUppercase() {
		String s="i am a student";
		String[] word=s.split(" ");
		for(int i=0;i<word.length;i++)
		{
			String s1=word[i];
			System.out.println(Character.toUpperCase(s1.charAt(0))+s1.substring(1)+" ");
		}
	}
	@Test
	public void swapTwoStrings() {
		String s="I am a student";
		String[]str=s.split(" ");
		String temp = str[str.length-1];  //it represents the last index
		str[str.length-1]=str[0];
		//second swap
		str[0]=temp;
		System.out.print(Arrays.toString(str));
	}
	@Test
	public void reverseWithoutReversingSpace() {
		String s="my name is king";
		String s1=s.replace(" " ,"");
		int index=s1.length()-1;
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)==' ') {
				System.out.print(" ");
			} 
			else
				System.out.print(s1.charAt(index--));  //Use current value, then subtract 1
	}	}	
	
	
	@Test
	public void panagramTest() {
		String s="The quick brown fox jumps over the lazy dog";
		String s1=s.toLowerCase();
		HashSet set=new HashSet();
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch>='a' && ch<='z') {
			set.add(ch);
		}
		}
	
	if(set.size()==26)
	{
		System.out.println(s1+ "is panagram");
	}else
		System.out.println(s1+ "is not panagram");
		
	}
	
	@Test
	public void maxAndMin() {
		int[]arr= {1,2,3,4,5};
		int max=arr[0];
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
			  max=arr[i];	
			}
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("max:"+max);
		System.out.println("min:"+min);
	}
	@Test
	public void secondMaxTest() {
		int[]arr= {200,56,65,98};
		int max=Integer.MIN_VALUE;  
		//2p-31 or -2*10tp 10
		int secmax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max) {
				secmax=max;
				max=arr[i];
			}else if(arr[i]>secmax && arr[i]!=secmax) {
				secmax=arr[i];
				
			}
		}
		//System.out.println(max);
		System.out.println(secmax);
	}
	
	@Test
	public void leftRotation() {
		int[]arr= {2,3,4,5,6};
		int temp=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
			
		}
		arr[arr.length-1]=temp;
		System.out.println(Arrays.toString(arr));
		
	}
	
	@Test
	public void leftRotationn() {
		int[]arr= {2,3,4,5,6};
		int temp=arr[0];
		for(int i=1;i<5;i++)
		{
			for(int j=0;j<arr.length-1;j++) {
				arr[j]=arr[j+1];
				
			}
			arr[arr.length-1]=temp;
			System.out.println(Arrays.toString(arr));
			
		}
		
	}
	
	@Test
	public void shiftZones() {
		int[]a= {0,0,0,0,1,2,3,3};
		int[]b=new int[a.length];
		int index=a.length-1;
		for(int i=b.length-1;i>=0;i--) {
			if(b[i]!=0) {
				a[index--]=b[i];
			}
		}
		System.out.println(Arrays.toString(a));
	}
	
	
	@Test
	public void sumArrayTest() {
		int[]a= {1,2,3,4};
		int[]b= {2,3,4,3,8,9};
		   //Finds the maximum length of both arrays, which is 4
		int max=Math.max(a.length,b.length);
		 //Creates a new array sum of size 4, initialized to [0, 0, 0, 0]
		int[]sum=new int[max];
		for(int i=0;i<max;i++)
		{
			if(i<a.length)
			{
				sum[i]+=a[i];
			}
			
			if(i<b.length)
			{
				sum[i]+=b[i];
			}
	}
		System.out.println(Arrays.toString(sum));
	}
	@Test
	public void duplicatedNumPosition() {
		int[]arr= {1,2,3,1,2,3,3,4};
		LinkedHashMap<Integer,ArrayList> hash=new LinkedHashMap<Integer, ArrayList>();
		for(int i=0;i<arr.length;i++)
		{
			if(hash.containsKey(arr[i]))
			{
				hash.get(arr[i]).add(i);
				
			}else {
				hash.put(arr[i],new ArrayList());
		}
		}
	
	for(Entry<Integer,ArrayList> map:hash.entrySet()) {
		if(map.getValue().size()>0) {
			System.out.println(map.getKey()+"-"+map.getValue());
		}
	}
	
		}
	@Test
	public void targetSum() {
		int[]arr= {1,2,3,5,6,7,8,1};
		int targetsum=9;
		LinkedHashSet set=new LinkedHashSet();
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==targetsum) {
					String sum=arr[i]>arr[j]?"("+arr[j]+","+arr[i]+")":"("+arr[j]+","+arr[i]+")";
					set.add(sum);
				}
			}
		}
		System.out.println(set);
	}
}
	
