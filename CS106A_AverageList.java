/**
 * File: CS106A_AverageList.java
 * ----------------------------
 * The CS106A_AverageList class reads exam scores ( as 
 * integers) one per line until the user enters a special 
 * sentinel value to signal the end of the input. At that 
 * point, the program prints the average of the numbers 
 * entered so far. 
 * 
 * Attributions:
 */

import acm.program.*;

public class CS106A_AverageList extends ConsoleProgram
{
	public void run()
	{
		startProgram();
	}
	
	
	private void startProgram()
	{
		println("This program takes the average of a list of integers.");
		println("Enter vlaues, one per line.");
		println("When you're finished, simply hit enter/return" +
				"witout entering a value to signal the end of the list.");
		int total = 0;
		int numbersTaken = 0;
		while(true){
			String userValue = readLine(" ? ");
			
			try {
				int numericVersionOfUserValue = Integer.parseInt(userValue);
				total += numericVersionOfUserValue;
				numbersTaken++;
			} catch (NumberFormatException n) { 
				/** 
				 * using parseInt() allows us to both convert the entry
				 * into a quantifiable integer and omit a sentinel,
				 * instead catching the NumberFormatException error
				 * thrown by an empty line to break the loop.
				 * */
				break;
			}
		}
		int average = total / numbersTaken;
		println("The average is: " + average + ".");
	}
}
