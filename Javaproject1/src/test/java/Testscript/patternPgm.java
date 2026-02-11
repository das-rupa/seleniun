package Testscript;

import org.testng.annotations.Test;

public class patternPgm {

	@Test
	public void tringleTest() {
		int space=3;
		int star=1;
		//run 4 times for 4 rows
		for(int i=1;i<=4;i++) {
			//Prints spaces before stars.
			for(int j=1;j<=space;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=star;k++) {
				System.out.print("*");
			}
			System.out.println();
			space--;
			star=star+2;  //Increase star count by 2 each row
		}
	}
	@Test
	public void traingleTest() {
		int space=3;
        int star=1;
        for(int i=1;i<=4;i++){
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }for(int k=1;k<=star;k++){
                System.out.print("*");
            }
            System.out.println();
            space--;
            star=star+1;
        }
        
        
    }
	}
	
	
	

