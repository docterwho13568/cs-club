/*Program Name:  ProfessorTestManager.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/5/25
 *Brief Description: Prints the student identifier and avarage test scores.
 *Description of inputs: 3 different test scores, first name, and last name.
 *Description of outputs: test score avarage, student identifier
*/

import java.util.Scanner;
import java.util.Random;

public class ProfessorTestManager
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    Random rand = new Random();
	    
	    String firstName, lastName, lastFourLetters, studentID;
	    int testScore1, testScore2, testScore3, randomNumber;
	    double testAvarage;
	    randomNumber = rand.nextInt(2024 - 23 + 1) + 23;
	    
	    System.out.println("******Professor's Test Management Program******\nEnter the student's first name: ");
	    firstName = input.nextLine();
	    
	    System.out.println("Enter the studetn's last name: ");
	    lastName = input.nextLine();
	    lastFourLetters = lastName.length() >= 4 ? lastName.substring(0, 4) : lastName;
	    
	    System.out.println("Enter test 1 score: ");
	    testScore1 = input.nextInt();
	    
	    System.out.println("Enter test 2 score: ");
	    testScore2 = input.nextInt();
	    
	    System.out.println("Enter test 3 score: ");
	    testScore3 = input.nextInt();
	    
	    testAvarage = (testScore1 + testScore2 + testScore3);
	    testAvarage = testAvarage/3;
	    studentID = firstName.charAt(0) + lastFourLetters + randomNumber;
	    
	    System.out.println(" ---Student Report--- ");
	    System.out.println("Avarage Exam Score: " + testAvarage);
	    System.out.println("Student Identifier: " + studentID);
	    System.out.println("Results saved for Professor’s recordkeeping. Have a great day grading!");
	    
	}
}