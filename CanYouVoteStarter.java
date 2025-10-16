import java.util.Scanner;
public class CanYouVoteStarter {

	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    int age, country, citizen; 
	   
	    //ask user for their age
		//get the users age
        System.out.println("What is your current age? ");
        age = input.nextInt();
        
        //ask what country a user is from? (lets use number mapping 1->country1, 2->country2, etc.
		//get the country they are from
        System.out.println("What country are you from?\n1-USA \n2-Austraia \n3-New Zealand \n4-Singapore? ");
        country = input.nextInt();
        
        //ask if they are a citizen
		//get if they are a citizen
        System.out.println("Are you a citizen of this country? \n1-Yes \n2-No ");
        citizen = input.nextInt();
        
        switch (country)
        {
            case 1:
                if (age >= 18 && citizen == 1)
                    System.out.println("You are able to vote");
                else
                    System.out.println("You cannot vote");
            break;
            case 2:
                if (age >= 16 && citizen == 1)
                    System.out.println("You are able to vote");
                else
                    System.out.println("You cannot vote");
            break;
            case 3: //I don't know why I added a citizen check.
                if (age >= 18 && (citizen == 1 || citizen == 2))
                    System.out.println("You are able to vote");
                else
                    System.out.println("You cannot vote");
            break;
            case 4:
                if (age >= 21 && citizen == 1)
                    System.out.println("You are able to vote");
                else
                    System.out.println("You cannot vote");
            break;
        }
        
	   	//Lets use USA -> 18 + citizen
		//Austria -> 16 + citizen
		//New Zealand -> 18 (no citizen requirement)
		//Singapore -> 21 + citizen
		//Define variables
		
		//utilize switch
		
			//country1
				//check if they are old enough AND a resident
			//country2
				//check they are old enough AND a resident
			//country3
				//check they are old enough 

	}

}
