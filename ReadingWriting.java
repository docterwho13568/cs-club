/*Program Name:  ReadingWriting.java
 *Author:        Adam De La Torre
 *Class:         CSC 110
 *Date Written:  10/16/25
 *Brief Description: Reads and writes in different files
 *Description of inputs:  N/A
 *Description of outputs: Test and output
*/

import java.io.*;
import java.util.Scanner;

public class ReadingWriting
{
	public static void main(String[] args) throws IOException {
		FileReader fileRead = new FileReader("test.txt");
		PrintWriter printFile = new PrintWriter("output.txt");
		Scanner input = new Scanner(fileRead);
		
		while(input.hasNextLine())
		{
		    String myLine = input.nextLine();
		    System.out.println(myLine);
		}
		
		System.out.println("All done!");
		
		printFile.println("Test me out!2");
		printFile.println("Here I goto2");
		printFile.println("Yes!2"); 
		printFile.close();
	}
}

/*
Test me out!2
Here I goto2
Yes!2 
output.txt
*/