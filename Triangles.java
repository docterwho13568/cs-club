/*Program Name: Triangles.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/10/25
 *Brief Description: Calculates the primeter and triangle type
 *Description of inputs: 3 sides of a triangle
 *Description of outputs: triangle perimiter, what kind of triange, and if it can be a triange
*/

import java.util.Scanner;

public class Triangles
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
		{
		    System.out.println("The side lengths provided cannot form a triangle.");
		    System.out.println("Adios Triangle!");
		}
		else   
		{
		    System.out.println("Perimeter: " + perim);
		    
		    if (side1 == side2 && side2 == side3 && side1 == side3)
		    {    
		        System.out.println("This tirangle is Equilateral");
		        System.out.println("Have a great Tri-day!");
		    }
		    else
		        if (side1 != side2 && side2 != side3 && side1 != side3)
		        {
		            System.out.println("This triangle is Scalene");
		            System.out.println("Have a great Tri-day!");
		        }
		        else
		        {
		            System.out.println("This triangle is Isosceles");
		            System.out.println("Have a great Tri-day!");
		        }
		}
	}
}

/* I spent roughly an hour trying to figure out how to calcluate if a tirangle was Isocelies
 * but then I realised that I could easily calculate if a triangle is Scalene. 
 * So I did that and I was able to get it to determine what kind of triangle it was.
*/

