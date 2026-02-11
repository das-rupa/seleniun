package patternPrograms;

import org.testng.annotations.Test;

public class TranigleClass1 {

@Test
  public void hlftraingleTest() {
	int rows=4;
	for(int i=1;i<=rows;i++) { //controls rows
		for(int j=1;j<=rows;j++) {  //controls coloums
			if(i>=j) {
				System.out.print("*");
			}else
				System.out.print(" ");
		}
		System.out.println();
	}
}
 @Test
public void patterenTwoTest() {
	int row=3;
	for(int i=1;i<=3;i++) {
		for(int j=1;j<=3;j++) {
			if(i<=j) {
				System.out.print("*");
			}
			else
				System.out.print(" ");
		}
		System.out.println();
	}
}
 @Test
  public void patternTest() {
	 int rows=3;
	 for(int i=1;i<=3;i++) {
		 for(int j=1;j<=3;j++) {
			 if((i+j)<=rows+1){
				System.out.print("*"); 
			 }else
				 System.out.print(" ");
		 }
		 System.out.println();
	 }
 }
 
 @Test
 public void test1() {
	 int rows=5;
	 for(int i=1;i<=rows;i++) {
		 for(int j=1;j<=rows;j++) {
			 if(i>=j) {
				 System.out.print(j+" ");
			 }else
				 System.out.print(" ");
		 }
		 System.out.println();
	 }
 }
 @Test
 public void reverseAndPrintSubstring() {
	 String s="hello";
	 s=new StringBuilder(s).reverse().toString();
	 for(int i=1;i<=s.length();i++) {
		 //This prints a substring of s from index 0 up to index i (excluding i).

         System.out.println(s.substring(0,i));
	 }
 }
 
// new StringBuilder(s) → creates a mutable StringBuilder from the original string.
// .reverse() → reverses the contents. "hellomam" becomes "mamolleh".
// .toString() → converts the reversed StringBuilder back to a String.
 
 @Test
  public void pyramid1() {
	 int n=4;
	 for(int i=1;i<=n;i++) {
		 //print space
		 for(int j=1;j<=n-i;j++) {
			 System.out.print(" ");
		 }
		 //print stars
		 for(int k=1;k<=(02 * i)-1;k++) {
			 System.out.print("*");
		 }
		 System.out.println();
	 }
 }
 @Test
 public void pyramid2() {
	 int row=6;
	 for(int i=1;i<=row;i++) {
		 for(int j=1;j<=2*(row-i);j++) {
			 System.out.print(" ");
		 }
		 //inc num
		 for(int k=1;k<=i;k++)
		 {
			 System.out.print(k+" ");
		 }
		 //decre number
		 for(int l=i-1;l>=1;l--) {
			 System.out.print(l+" ");
		 }
		 System.out.println();
	 }
 }
}
