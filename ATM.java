/*Program Name:  ATM.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/9/25
 *Brief Description: withdraling and checking the balance of an ATM.
 *This program demonstrates the use of else if statements.
 *Description of inputs: balance and withdrawl amount
 *Description of outputs: Overdraft and how much you've withdrawled and current balance
*/

// ask user for current ballance
// ask user for withdrawl amount

import java.util.Scanner;

public class ATM
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    float balance, withdrawl, overdraft, deposite; 
	    
	    System.out.println("What is your current balance? ");
	    balance = input.nextFloat();
	    
	    System.out.println("How much money do you want to withdrawl? ");
	    withdrawl = input.nextFloat();
	    
	    overdraft = withdrawl - balance;
	    
	    if (balance <= 0)
	    {
	        System.out.println("You don't have any money to withdrawl");
	        System.out.println("You need $" + overdraft);
	    }
    	else
    	    if (balance == withdrawl)
	            System.out.println("You are withdrawling your whole balance of $" + balance);
	        else
	            if (balance < withdrawl)
                {
	                System.out.println("You don't have $" + withdrawl + " to withdrawl!");
	                System.out.println("You still need $" + overdraft + " to withdrawl $" + withdrawl);
	            }
	            else
	            {
	                System.out.println("You are withdrawling $" + withdrawl + " from your balance of $" + balance);
	                balance -= withdrawl;
	                System.out.println("Your new current balance is $" + balance);
	            }
        System.out.println("Have a great day!");
        }
}
