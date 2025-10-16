/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

import java.util.Random;
import java.util.Scanner;

enum Moves
{
    ROCK, PAPER, SCISSORS
}

public class Main
{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		//validation
		
		System.out.println("What is your name?");
		String name = input.nextLine();
		
		//validation
		
		System.out.println("How many rounds would you like to play?");
		int rounds = input.nextInt();
		
		for (int i = rounds; i > 0; i--)
		{
		    
		}
		    
	}
}