/*Program Name:  ClassCost.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/2/25
 *Brief Description: Calculates the total amount spent on this class by everybody
 *Description of inputs:  N/A
 *Description of outputs: The totall collective cost of the class
*/

public class ClassCost
{
	public static void main(String[] args) {
	    double costOfCredit = 139.99;
	    int creditForCourse = 4;
	    int numberOfStudents = 21;
	    double costOfClass; 
	    
	    costOfClass = costOfCredit * creditForCourse * numberOfStudents;
		System.out.println("total course cost = $" + costOfClass);
		
		costOfClass = costOfCredit * creditForCourse * (numberOfStudents + 2);
		System.out.println("total course cost with new students = $" + costOfClass);
	}
}