/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
// reads in a string
// does this untill the user types stop

// implument for each string you read, count how many uppercase letters there are 

import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    int upperCount = 0;
	    String phrase = "";
	    char charComp;
	    
	    do {
	        System.out.println("Enter a phrase: ");
	        phrase = input.nextLine();
	        
	        for(int i = phrase.length() - 1; i >= 0; i--) {
	            charComp = Character.toUpperCase(phrase.charAt(i));
	            if (phrase.charAt(i) == (charComp));
	                upperCount++;
	        }
	        System.out.println(upperCount);
	    } while (!phrase.equalsIgnoreCase("Stop"));
	}
}