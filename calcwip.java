/*Program Name: BookLook.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/16/25
 *Brief Description: Compares to see if the book you entered is the same as another book
 *Description of inputs: Book, Book price
 *Description of outputs: Displays if the book and price are the same
*/

/*
  Calculate the area of a circle (π * radius * radius)
  Calculate the area of a rectangle (length * width)
  Calculate the area of a triangle (base * height / 2)
  Calculate the volume of a cylinder (π * r * r * h)
*/


import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    int calc;
	    double rad, leng, widt, base, high, finalCalc;
	    
	    System.out.println("What would you like to calculate? Enter a number between 1 - 4");
	    System.out.println("1 = Calculate the area of a circle (π * radius * radius)");
	    System.out.println("2 = Calculate the area of a rectangle (length * width)");
	    System.out.println("3 = Calculate the area of a triangle (base * height / 2)");
	    System.out.println("4 = Calculate the volume of a cylinder (π * r * r * h)");
	    calc = input.nextInt();
	    
	    if (calc <= 4 && calc >= 1)
	    {
            switch (calc)
            {
                case 1:
                    System.out.println("You have selected area of a circle");
                    System.out.println("What is the radius of the circle?");
                    rad = input.nextDouble();
                    
                    if (rad < 0)
                        System.out.println("Error! " + rad + " Is not a valid length!\nEnd Program.");
                    else
                        {
                        finalCalc = (Math.PI * Math.pow(rad, 2));
                        System.out.printf("The area of the circle is %.3f", finalCalc);
                        }
                break;
                case 2:
                    System.out.println("You have selected area of a rectangle");
                    System.out.println("What is the length of the rectangle?");
                    leng = input.nextDouble();
                    
                    System.out.println("What is the width of the rectangle?");
                    widt = input.nextDouble();
                    
                    if (leng < 0 || widt < 0)
                    {
                        if (leng < 0 && widt < 0)
                            System.out.println("Error! both " + leng + " and " + widt + " are invalid lengths!\nEnd Program.");
                        else if (leng < 0)
                            System.out.println("Error! " + leng + " is not a valid length!\nEnd Program.");
                        else
                            System.out.println("Error! " + widt + " is not a valid width!\nEnd Program.");
                    }
                    else
                    {
                        finalCalc = (leng * widt);
                        System.out.printf("The area of this triangle is %.3f", finalCalc);
                    }
                break;
                case 3:
                    System.out.println("You have selected area of a triangle");
                    System.out.println("What is the base of the triangle?");
                    base = input.nextDouble();
                    
                    System.out.println("What is the height of the triangle?");
                    high = input.nextDouble();
                    
                    if (base < 0 || high < 0)
                    {
                        if (base < 0 && high < 0)
                            System.out.println("Error! both " + base + " and " + high + " are invalid lengths!\nEnd Program.");
                        else if (base < 0)
                            System.out.println("Error! " + base + " is not a valid base!\nEnd Program.");
                        else
                            System.out.println("Error! " + high + " is not a valid height!\nEnd Program.");
                    }
                    else
                    {
                        finalCalc = (base * high) / 2;
                        System.out.printf("The area of this triangle is %.3f", finalCalc);
                    }
                break;
                case 4:
                    System.out.println("You have selected volume of a cylinder");
                    System.out.println("What is the radius of the cylinder?");
                    rad = input.nextDouble();
                    
                    System.out.println("What is the height of the cylinder?");
                    high = input.nextDouble();
                    
                    if (rad < 0 || high < 0)
                    {
                        if (rad < 0 && high < 0)
                            System.out.println("Error! both " + rad + " and " + high + " are invalid lengths!\nEnd Program.");
                        else if (rad < 0)
                            System.out.println("Error! " + rad + " is not a valid radius!\nEnd Program.");
                        else
                            System.out.println("Error! " + high + " is not a valid height!\nEnd Program.");
                    }
                    else
                    {
                        finalCalc = (high * Math.pow(rad, 2) * Math.PI);
                        System.out.printf("The volume of this cylinder is %.3f", finalCalc);
                    }
                    
            }
	    }
	    else
	        System.out.println("Error! " + calc + " is not a valid input!\nEnd Program.");
	    }
}