/*Program Name: BookLook.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  9/16/25
 *Brief Description: Compares to see if the book you entered is the same as another book
 *Description of inputs: Book, Book price
 *Description of outputs: Displays if the book and price are the same
*/

/*read in the title of a book
 *read in the price of the book
 *
 *defind a book title we are looking for 
 *define the price ffor that book
 *
 *check if the book we asked the user for is the book we are looking for
 *check to see if they are the same price
*/

import java.util.Scanner;

public class BookLook
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    String bookLook;
	    double bookLookPrice;
	    
	    final String BOOK = "Java for dummies";
	    final double BOOKPRICE = 35.56;
	    
	    System.out.println("What is the book you are looking for? ");
	    bookLook = input.nextLine();
	    
	    System.out.println("What is the price of the book? ");
	    bookLookPrice = input.nextDouble();
	    
	    if (bookLook.equalsIgnoreCase(BOOK))
	    {
	        System.out.println("This book is the same!");
	        if (Math.abs(bookLookPrice - BOOKPRICE) < 0.001)
	            System.out.println("The price is also the same");
            else
                System.out.println("But the price is not the same");
	    }
        else
        {
            System.out.println("This book is not the same!");
            if (Math.abs(bookLookPrice - BOOKPRICE) < 0.001)
                System.out.println("But the price is the same");
        }
        
        //Comparing practice 
        if (bookLook.compareToIgnoreCase(BOOK) < 0)
            System.out.println("This book is alphabetically less");
        else if (bookLook.compareToIgnoreCase(BOOK) > 0)
            System.out.println("This book is alphabetically more");
    
	}
}