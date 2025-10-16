/*Program Name:  ClassCost.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/2/25
 *Brief Description: Calculates the total amount spent on this class by everybody
 *Description of inputs:  N/A
 *Description of outputs: The totall collective cost of the class
*/

import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    int side1, side2, side3, perim;
	    
		System.out.println("**************Triangle***************************");
		System.out.println("Please enter the first side length: ");
		side1 = input.nextInt();
		
		System.out.println("Please enter the second side length: ");
		side2 = input.nextInt();
		
		System.out.println("Please enter the third side length: ");
		side3 = input.nextInt();
		
		perim = side1 + side2 + side3;
		
		if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) 
		    System.out.println("The side lengths provided cannot form a triangle.");
		else   
		{
		    System.out.println("Perimeter: " + perim);
		    
		    if (side1 == side2 && side2 == side3 && side1 == side3)
		    {    
		        System.out.println("This tirangle is Equilateral");
		    }
		    else
		        if
		    
		}
	}
}