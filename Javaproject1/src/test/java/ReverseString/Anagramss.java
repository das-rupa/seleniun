package ReverseString;

import java.util.ArrayList;

import java.util.Arrays;
import org.testng.annotations.Test;


public class Anagramss {

	@Test
	public void anagramTest() {
		String s1="Read";
		String s2="Dear";
		
		if(s1.length()==s2.length())
		{
			char[] ch1 = s1.toLowerCase().toCharArray();
			char[] ch2 = s2.toLowerCase().toCharArray();
			
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			
			if(Arrays.equals(ch1,ch2))
			{
				System.out.println(s1+ "and" +s2+  "are anagrams");
			}
		else
			System.out.println(s1+ "and" +s2+  "are not anagrams");
	}
	}


	@Test
	public void swapTest() {
		String s1="puja";
		
		String s2="lija";
		
		System.out.println("Before swapping");
		System.out.println("s1:"+s1);
		System.out.println("s1:"+s2);
		
		s1+=s2;  //s1=s1+s2;
		//initialize s2
		s2=s1.substring(0,s1.length()-s2.length());
		//reinitialize s1
		s1=s1.substring(s2.length());
		System.out.println("after swapping");
		System.out.println("s1:"+s1);
		System.out.println("s2:"+s2);
	}
	@Test
	public void findSubstringTest() {
		String s="sum";
		for(int i=0;i<=s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String s1= s.substring(i,j);
				//greater than 2 or greaterthan or equal to 2
				if(s1.length()>=2) {
					System.out.println(s1);
				}
			}
		}
	}
	
	@Test
	public void substringPalidrome() {
		String s="aabbabac";
		for(int i=0;i<=s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String s1=s.substring(i,j);
				String s2=new StringBuilder(s1).reverse().toString();
				if(s1.equals(s2)) {
					System.out.println(s1+" ");
				}
				}
		}
	}
	@Test
	public void substringLengthPalidrome() {
		String s="abcbadabcbaxyz";
		int length=0;
		String s3="";
		for(int i=0;i<=s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String s1=s.substring(i,j);
				String s2=new StringBuilder(s1).reverse().toString();
				if(s1.equals(s2) && length<s1.length()) {
					length=s1.length();
					s3=s1;
				}
			}
	}
		System.out.println(s3);
	}
	@Test
	public void compressStringTest() {
		String s="ruppaallii";
		int count=1;
		for(int i=0;i<s.length()-1;i++) {
			if(s.charAt(i)==s.charAt(i+1)) {
				count++;
			}else {
				System.out.println(s.charAt(i)+""+count);
				count=1;
			}
		}
		//After the loop ends, the last group of characters (which hasn't been printed yet) is printed here.
		System.out.println(s.charAt(s.length()-1)+""+count);
	}
	
	@Test
	public void expandStringg() {
		String s= "a3b2c4";
		for(int i=0;i<s.length();i=i+=2) 
		{
		  int count=s.charAt(i+1)-48;
		  char ch=s.charAt(i);
		  for(int j=1;j<count;j++)
		  {
			  System.out.println(ch);
		  }
		}
	}
	
	@Test
	public void balancedStrinngTest() {
		String s="()[]{}";
		ArrayList<Character> list=new ArrayList<Character>();
		for(int i=0;i<s.length();i++)
		{
			if(list.size()>0 && (s.charAt(i)==')' && list.get(list.size()-1)=='(')
					|| (s.charAt(i)==']' && list.get(list.size()-1)=='[')
					|| (s.charAt(i)=='}' && list.get(list.size()-1)=='{')) {
				list.remove(list.get(list.size()-1));
			}else
				list.add(s.charAt(i));
		}
	if(list.isEmpty())
	{
		System.out.println(s+"is balanced");
	}else
		System.out.println(s+"is not balanced");
}

	@Test
	public void swapTestt() {
		String word1="Bat";
		String word2="man";
		
		if(word1.length()==word2.length())
		{
			char[] ch=word1.toLowerCase().toCharArray();
			char[] chh=word2.toLowerCase().toCharArray();
			word1=word1+word2;
			
			int n=word1.length();
			int k=word2.length();
			
			word2=word1.substring(0,word1.length()-word2.length());
			word1=word1.substring(word2.length());
			
			System.out.println(word2);
			System.out.println(word1);
		}
	}
		
	
}
