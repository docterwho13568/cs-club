/*Program Name:  loopDemo2.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/23/25
 *Brief Description: A while loop checking if you're old enough to drive
 *This program demonstrates the use of while loops
 *Description of inputs: age
 *Description of outputs: how many years older you need to be to drive, if you can drive
*/

// Ask the user for their age 
// As long as the user is not old enough to drive 
// Tell them you need to be X years older 

import java.util.Scanner;

public class loopDemo2
{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		int age;
		
		System.out.println("What is your current age? ");
		age = input.nextInt();
		
		while(age < 16)
		{
		    System.out.println("You are not old enough to drive!");
		    System.out.println("You need to be " + (16 - age) + " years older to drive\n");
		    System.out.println("What is your current age? ");
	    	age = input.nextInt();
		}
		
		System.out.println("\nYou are old enough to drive!");
	}
}