// Practice 1

import java.util.Scanner;

public class Practice1
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    int num = input.nextInt();
	    
	    if (num < 5 || num > 20)
	    {
	        System.out.println("Invalid Quantity");
	    }
	    else
	    {
	        System.out.println("Quantity Accepted");
	    }		
	}
}