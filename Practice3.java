// Practice 3

// Input how many cars between 0 and 5000
// What kind of vehicle is it?


import java.util.Scanner;

public class Practice3
{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		String vehicleType = "", yn = "";
		int numOfVehicles, total = 0;
		final int CAR = 2;
		final int TRUCK = 5;
		boolean onShift = true;
		
		while (onShift)
		{
    		System.out.println("How many cars are passing through the toll booth?");
    		numOfVehicles = input.nextInt();
    		input.nextLine();
    		
    		while (numOfVehicles < 0 || numOfVehicles > 5000)
    		{
    		    System.out.println("Invalid input, How many cars are passing through the toll booth?");
    		    numOfVehicles = input.nextInt();
    		    input.nextLine();
    		}
    		
    		for (int i = numOfVehicles; i > 0; i--)
    		{
    		    System.out.println("What is the vehicle type? (C/T)");
    		    vehicleType = input.nextLine();
    		    
    		    if (vehicleType.equalsIgnoreCase("C"))
    		    {
    		        total += CAR;
    		    }
    		    else if (vehicleType.equalsIgnoreCase("T"))
    		    {
    		        total += TRUCK;
    		    }
    		    else
    		    {
    		        System.out.println("Invalid vehicle type, Skipping fee.");
    		    }
    		    
    		    vehicleType = "";
    		}
    		
    		System.out.println("\nTotal ammount collected: $" + total);
    		System.out.println("Are there more baches of cars to go through? (Yes/No)");
    		yn = input.nextLine();
    		
    		/* while (!yn.equalsIgnoreCase("yes") || !yn.equalsIgnoreCase("no"))
    		{
    		    System.out.println("Are there more baches of cars to go through? (Yes/No)");
    		    yn = input.nextLine();
    		} */
    		
    		if (yn.equalsIgnoreCase("no"))
    		{
    		    onShift = false;
    		}
    		else if (yn.equalsIgnoreCase("yes"));
    		{
    		    onShift = true;
    		}
		}
		
		System.out.println("All done for the day - clocking out");
	}
}