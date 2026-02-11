package javapackage;

public class Animall {

	Animall() {
		System.out.println("print animal");
		
	}
}
	class Cat extends Animall {
		Cat(){
			super();
			System.out.println("print cat");
				
			}
	}
	
	class mainClass {
		public static void main(String[]args) {
			Cat cobj=new Cat();
			
		}
		
	}
	

