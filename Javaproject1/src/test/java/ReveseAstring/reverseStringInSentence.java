package ReveseAstring;

import java.util.Scanner;
import org.testng.annotations.Test;

public class reverseStringInSentence {

	@Test
	public void reverseOneWordAsentence() {
		System.out.println("enter the sentence");
		Scanner sc=new Scanner(System.in);
		String sen=sc.nextLine();
		System.out.println("enter the word to reverse");
		String target=sc.next();
		String[]words=sen.split(" ");
		StringBuilder result=new StringBuilder();
		
		for(String word:words) {
			if(word.equals(target)) {
				result.append(new StringBuilder(word).reverse().toString()).append(" ");
				
			}
			else {
				result.append(word).append(" ");
			}
		}
		System.out.println(result.toString().trim());
			
		
	}
}
