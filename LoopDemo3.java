/*Program Name: loopDemo3.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/25/25
 *Brief Description: Ask you over and over for a phrase and counts amount of upper case letters
 *Description of inputs: phrase (phrase, stop)
 *Description of outputs: Num of upper case, repeat
*/

// reads in a string
// does this untill the user types stop

// implument for each string you read, count how many uppercase letters there are 

import java.util.Scanner;

public class LoopDemo3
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
	            charComp = phrase.charAt(i);
	            if (charComp == Character.toUpperCase(phrase.charAt(i)))
	                upperCount++;
	        }
	        System.out.println("Upper case count " + upperCount);
	    } while (!phrase.equalsIgnoreCase("Stop"));
	    
	    System.out.println("Have a good day");
	}
}