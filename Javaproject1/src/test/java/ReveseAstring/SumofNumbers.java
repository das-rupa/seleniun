package ReveseAstring;

import java.util.Scanner;
import org.testng.annotations.Test;


public class SumofNumbers {

	@Test
	public void addThenumInStringTest() {
		String s="229";
		int sum=0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch>='0' && ch<='9')
			{
				//to convert the char digit in to actual num
				
				sum=sum+ch-48;  //sum+=character.getnumericvalue(ch)
			}
		}
		System.out.println(sum);
		
	}
	@Test
	public void countAlphabetdigitSpecialCharTest() {
		String s="abc123@#$##";
		int alphacount=0;
		int digitcount=0;
		int specialcount=0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch>='0'&& ch<='9')
			{
				digitcount++;
			}else if((ch>='a' && ch<'z') || (ch>='A' && ch<='Z'))
			{
				alphacount++;
			}else
				specialcount++;
		}
		System.out.println("digit:"+digitcount);
		System.out.println("alphabet:"+alphacount);
        System.out.println("special"+specialcount);				
	}
	@Test
	public void reverseAstringTest() {
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a Word...");
		String s=scan.next();
		scan.close();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			rev+=ch;
		}
		System.out.println(rev);
	}
	
	
}
