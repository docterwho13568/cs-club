/*Program Name: LoopDemo.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/18/25
 *Brief Description: Repeats each letter of an inputed string
 *Description of inputs: one line of text
 *Description of outputs: each character in the inputed line of text
*/

//read in a string from the user
//print if the string one character at each time (one character on each line)
//"Jeff"
//J
//e
//f
//f

import java.util.Scanner;
public class LoopDemo
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    String word;
	    word = input.nextLine();
		
		for (int i = 0; i < word.length(); i++)
		{
	        char current = word.charAt(i);
	        System.out.println(current);
        }
	}
}