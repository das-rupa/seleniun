package javapackage;

import org.testng.annotations.Test;

public class JavaConcept {

		
		String name;
		int age;
		
		JavaConcept(){
			this("puja",22);
		}
		
		JavaConcept(String name , int age){
			this.name=name;
			this.age=age;
		}
		void display() {
			System.out.println("name" + name + "age" + age);
		}
		
		public static void main(String[] args) {
			JavaConcept obj=new JavaConcept();
			JavaConcept obj1=new JavaConcept("niki" , 12);
			obj.display();
			obj1.display();
			
		}
		
	}

