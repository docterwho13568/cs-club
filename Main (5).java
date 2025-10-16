/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    
	    Scanner myScan = new Scanner(System.in);
	    System.out.println("Enter your age:");
	    int age;
	    while(!myScan.hasNextInt()) {
	         myScan.nextLine();
	        System.out.println("enter a number!");
	    } 
	    age = myScan.nextInt();
	    myScan.nextLine();
	    
	    while(age < 16) {
	        System.out.println("you need to be " + (16 - age) + " yrs older");
	        System.out.println("re-Enter your age:");
	        while(!myScan.hasNextInt()) {
    	         myScan.nextLine();
    	        System.out.println("enter a number!");
    	    } 
    	    age = myScan.nextInt();
	    }
	    System.out.println("your old enough!");
	    //ask the user for their age
	    
	    //as long as the user is not old enough to drive
	    
	    //tell them you need to be X yrs older - come back later
		
	}
}