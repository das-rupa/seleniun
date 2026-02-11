package withOutusingCollection;

import org.testng.annotations.Test;

public class RemoveDuplicateTest {

	@Test
	public void fetchDuplicateTest() {
		String input="madam";
		String duplicates="";
		for(int i=0;i<input.length();i++)
		{
			char ch=input.charAt(i);
			if(input.indexOf(ch)!=i && duplicates.indexOf(ch)== -1)
			{
				duplicates+=ch;
			}
		}
		System.out.println("duplicates"+  duplicates);
	}
	
	@Test
	public void duplicateTest() {
		int[]arr= {1,2,3,2,3,4,5};
		for(int i=0;i<arr.length;i++)
		{
			int count=0;
			for(int j=0;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					count++;
				}
			}
			if(count>1)
			{
				System.out.println(arr[i]+ " ");
			}
		}
	}
	@Test
	public void occerenceTest() {
	   String s="rupalirupali";
	   for(int i=0;i<s.length();i++) {
		   
	   }
	}
}


