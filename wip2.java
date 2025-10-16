/*Program Name:  .java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  10/2/2025
 *Brief Description: Play a game of rock paper scissors with a commputer
 *Description of inputs:  Name, rounds, move, play again
 *Description of outputs: Computer moves, wins, loses, ties, retry. 
*/

import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        System.out.println("What is your name?");
        String name = input.nextLine();

        boolean playAgain = true;

        while (playAgain) 
        {
            System.out.println("How many rounds would you like to play? ");
            int rounds = input.nextInt();
            input.nextLine();

            int playerWins = 0;
            int computerWins = 0;
            int ties = 0;
            int round = 0;

            for (int i = rounds; i > 0; i--) 
            {
                round++;
                System.out.println("Round:" + round);
                String[] moves = {"rock", "paper", "scissors"};
                String computerMove = moves[random.nextInt(3)];

                System.out.println("Enter your move: Rock, Paper, or Scissors");
                String playerMove = input.nextLine();

                while (!playerMove.equalsIgnoreCase("rock") && !playerMove.equalsIgnoreCase("paper")
                && !playerMove.equalsIgnoreCase("scissors")) 
                {
                    System.out.print("Invalid move! Please enter Rock, Paper, or Scissors: ");
                    playerMove = input.nextLine();
                }

                System.out.println(name + " played " + playerMove + 
                                   " - Computer played " + computerMove);

                if (playerMove.equals(computerMove))
                {
                    System.out.println("It's a tie!");
                    ties++;
                } 
                else if ((playerMove.equals("rock") && computerMove.equals("scissors")) ||
                (playerMove.equals("paper") && computerMove.equals("rock")) ||
                (playerMove.equals("scissors") && computerMove.equals("paper")))
                {
                    System.out.println("You won this round!");
                    playerWins++;
                    
                }
                else 
                {
                    System.out.println("You lost this round!");
                    computerWins++;
                }
            }

            double playerWinPercent = (playerWins * 100.0) / rounds;
            double computerWinPercent = (computerWins * 100.0) / rounds;

            System.out.println("Final Results:");
            System.out.printf("%s - you won %.1f%% of the time (%d wins)%n", name, playerWinPercent, playerWins);
            System.out.printf("Computer - won %.1f%% of the time (%d wins)%n", computerWinPercent, computerWins);
            System.out.println("Ties: " + ties);

            if (playerWins > computerWins)
            {
                System.out.println("Congratulations " + name + "! You win!");
            }
            else if (playerWins < computerWins)
            {
                System.out.println("You lost the game " + name + "! Better luck next time.");
            }
            else
            {
                System.out.println("The game was a tie!");
            }

            System.out.println("Would you like to play again? Yes or No: ");
            String response = input.nextLine();
            if (response.equalsIgnoreCase("no")) 
            {
                playAgain = false;
            }
        }
    }
}

/* tests
TEST 1 ----------------------------------------------------
What is your name?
Adam
How many rounds would you like to play? 
5
Round:1
Enter your move: Rock, Paper, or Scissors
r
Invalid move! Please enter Rock, Paper, or Scissors: rock
Adam played rock - Computer played scissors
You won this round!
Round:2
Enter your move: Rock, Paper, or Scissors
paper
Adam played paper - Computer played scissors
You lost this round!
Round:3
Enter your move: Rock, Paper, or Scissors
scisors
Invalid move! Please enter Rock, Paper, or Scissors: Scissors
Adam played Scissors - Computer played paper
You lost this round!
Round:4
Enter your move: Rock, Paper, or Scissors
pApEr
Adam played pApEr - Computer played paper
You lost this round!
Round:5
Enter your move: Rock, Paper, or Scissors
ROCK
Adam played ROCK - Computer played scissors
You lost this round!
Final Results:
Adam - you won 20.0% of the time (1 wins)
Computer - won 80.0% of the time (4 wins)
Ties: 0
You lost the game Adam! Better luck next time.
Would you like to play again? Yes or No: 
no

TEST 2 ----------------------------------------------------

*/
