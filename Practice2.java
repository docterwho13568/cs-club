// Practice 2

import java.util.Scanner;

public class Practice2
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    System.out.println("Enter a number");
	    int num = input.nextInt();
	    
	    while (num >= 0)
	    {
	        for (int i = num; i >= 0; i--)
	        {
	            if (i % 2 == 0)
	            {
	                System.out.println(i);
	            }
	        }
	        
	        System.out.println("Enter another number");
	        num = input.nextInt();
	    }
	    
	    System.out.println("Program Ended.");
	}
}