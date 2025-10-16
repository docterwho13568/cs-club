/*Program Name:  TestScores.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/4/25
 *Brief Description: Prints the users name and avarage test scores.
 *Description of inputs: First name, Last name, 3 different test scores.
 *Description of outputs: Fist name, test score avarage
*/

/* read in a name that is entered as first last
 * store the first name
 * store the last name
 * read in three test scores
 * compute the average test score for the user
 * print out the users first name an test avarage
*/

import java.util.Scanner;

public class TestScores
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    String firstName, lastName;
	    float testScore1, testScore2, testScore3;
	    
	    System.out.println("Please enter your full name: ");
	    firstName = input.next();
	    lastName = input.nextLine();
	    
	    System.out.println("Please enter your test scores: ");
	    testScore1 = input.nextFloat();
	    testScore2 = input.nextFloat();
	    testScore3 = input.nextFloat();
	    
	    float testAvarage = (testScore1 + testScore2 + testScore3)/3;
	    
	    System.out.println("Fist Name: " + firstName + "\nTest Avarage: " + testAvarage + "%");
	}
}