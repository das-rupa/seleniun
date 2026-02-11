package ReveseAstring;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import org.testng.annotations.Test;


public class RevverseAstringStringpgms {

	@Test
	public void test(){
		// TODO Auto-generated method stub

	String s="rupali";
	for(int i=s.length()-1;i>=0;i--)
	{
		char ch = s.charAt(i);
		System.out.print(ch);
	}
		
	}
	@Test
	public void palidromeReverseStringTest() {
		String s="mam";   //mam
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			char ch = s.charAt(i);
			rev+=ch;
			
		}
//		System.out.println(s);
//		System.out.println(rev);
//		
		if(s.equals(rev)) {  //equals
			System.out.println(s+"string is palindrome");
		}
		else
			System.out.println(s+"string is not palidrome");
		
	}
	@Test
	public void OccerenceofCharTest() {
		String s="rupalirupali";
		LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(map.containsKey(ch)) {
				map.put(ch,map.get(ch)+1);
			}else
				map.put(ch,1);
				
			}
			System.out.println(map);
		}
	 @Test
    public void printDuplicateVlueTest() {
		 String s="rupalirupali";
			LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character,Integer>();
			for(int i=0;i<s.length();i++) {
				char ch = s.charAt(i);
				if(map.containsKey(ch)) {
					map.put(ch,map.get(ch)+1);
				}else
					map.put(ch,1);
			}
			for(Entry<Character,Integer> mapp:map.entrySet())
			{
				//print unique value
				if(mapp.getValue()>1) {
					//System.out.println(mapp.getKey()+""+mapp.getValue()+" ");
					System.out.println(mapp.getKey());
				}
			}
    	}
	 
	 @Test
	 public void removeDuplicateTestt() {
		 String st="rupalirupali";
		 //it doesnot allow the duplicate and it follow the insertion order
		  LinkedHashSet set=new LinkedHashSet();
		 for(int i=0;i<st.length();i++)
		 {
			 //add mtd will set the value to set
			 set.add(st.charAt(i));
		 }
		 
		 System.out.println(set);
	
	 }
	
}

    
	


