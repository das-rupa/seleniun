package primenumberPkg;

import org.testng.annotations.Test;

public class primeclass {

	@Test
	public void primenum() {
		int num=1;
		boolean flag=true;
		for(int i=2;i<=num-1;i++) {
			if(num%i==0) {
				//no num is divisible by 2
				flag=false;
				break;
			}
		}
		//if there is no divisors between 2 to n-1
		if(flag==true) {
			System.out.println(num + "is a prime");
		}else
			System.out.println(num + "is not a prime");
	}
	@Test
	public void primenumm() {
		int num=1;
		boolean flag=true;
		if(num<2) {
			flag=false;
		}else {
			for(int i=2;i<=num-1;i++) {
				if(num%i==0) {
					flag=false;
					break;
				}
			}
		}
		if(flag==true) {
			System.out.println(num + "is a prime");
		}else
			System.out.println(num + "is not a prime");
	}
	@Test
	public void fibonaciseries() {
		int a=0;
		int b=1;
		for(int i=1;i<=10;i++)
		{
			System.out.println(a+ " ");
			int c=a+b;
			a=b;
			b=c;
			
		}
	}
	@Test
	public void factorialNum() {
		int num=9;
		int produc=1;
		for(int i=1;i<=num;i++)  //from 1 to it is multiply to 9
		{
			produc=produc*i;
		}
		System.out.println(produc);
	}
	
	@Test
	public void powerNum() {
		int num=7;
		int power=3;
		int prod=1;  //storing the product purpose we create this
		for(int i=1;i<=power;i++)
		{
			prod=prod*num;
		}
		System.out.println(prod);
	}
	
	@Test
	public void swapNum() {
		int a=10;
		int b=20;
		System.out.println("before swapping");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swapping");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
	}
	
	@Test
	public void palidromeNum() {
		int num=1221;
		int rev=0;
		int temp=num;  //Store original number in temp for comparison
		while(num>0) {
			int d=num%10;  //Extract the last digit
			rev=rev*10+d;  //Add digit to reversed number
			num=num/10;    //Remove the last digit from num
		}
		if(rev==temp) {
			System.out.println(temp+ "is palidrome");
		}else
			System.out.println(temp+ "is not a palidrome");
		
	}
	@Test
	public void denominationOfCurrency() {
		int num=2150;
		int[]notes= {2000,500,200,100,50,20,10,5,2,1};
		for(int i=0;i<notes.length;i++)
		{
			int deno=num/notes[i];
			System.out.println(notes[i]+"-"+deno);
			num=num%notes[i];
		}
	}
	@Test
	public void numDivisibility() {
		int num=21;
		if(num%5==0||num%4==0) {
			System.out.println("hiBye");
		}else if(num%3==0) {
			System.out.println("hii");
		}else if(num%5==0)
		{
			System.out.println("bye");
		}
	}
}
