import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Program gives information and output results for the inserted string
 * @author Philimon Tegegn
 * @version 17.0
 * @since 2025-09-22
 */
public class Project1 
{

	/**
	 * Main method
	 * @param args used for command line arguments
	 */
	public static void main(String[] args) 
	{
		Scanner in = new Scanner(System.in);
		
		boolean userOptionIsZero = false; // variable to check if the inserted user option is zero
		
		String userString = enterNewList(in); // get the inserted string by the user
		
		do 
		{
			System.out.println("Please make a selection: ");
			System.out.println("1) Display List Ordered ");
			System.out.println("2) Display Full Names ");
			System.out.println("3) Display Single Names ");
			System.out.println("4) Display Name Statistics ");
			System.out.println("5) Display Names with Even Length ");
			System.out.println("6) Display Names with Odd Length ");
			System.out.println("7) Display Names not Capitalized ");
			System.out.println("8) Display Most Frequent Name ");
			System.out.println("9) Enter new list of Names ");
			System.out.println("0) Quit Program ");
			
			int userOption = in.nextInt(); // Take the input for the user option
			in.nextLine(); // consuming any leftover newlines

			
			// check what option the user selects
			if ( userOption == 1 ) 
			{
				displayNamesOrdered(userString);
			}
			else if ( userOption == 2 ) 
			{
				displayFullNames(userString);
			}
			else if ( userOption == 3 ) 
			{
				displaySingleNames(userString);
			}
			else if ( userOption == 4 ) 
			{
				displayNameStatistics(userString);
			}
			else if ( userOption == 5 ) 
			{
				displayEvenLengthNames(userString);
			}
			else if ( userOption == 6 ) 
			{
				displayOddLengthNames(userString);
			}
			else if ( userOption == 7 ) 
			{
				displayNonCapitalizedNames(userString);
			}
			else if ( userOption == 8 ) 
			{
				displayMostFrequentName(userString);
			}
			else if ( userOption == 9 ) 
			{
				userString = enterNewList(in); // replacing the previous string with the new string
			}
			else if ( userOption == 0 ) 
			{
				userOptionIsZero = true;
				System.out.println("Program Exiting");
			}// end of condition
			
			
		} while ( !userOptionIsZero ); // end of do while loop
		
		
		
	}// end of main
	
	
	/**
	 * Displays the names ordered
	 * @param getString The string inserted from the user
	 * @return none
	 */
	public static void displayNamesOrdered ( String getString ) 
	{
		String[] wordsList = getString.split(","); // separating the user strings into arrays of words
		Arrays.sort(wordsList, String.CASE_INSENSITIVE_ORDER);
		System.out.println( Arrays.toString(wordsList) );
	}// end of displayNamesOrdered method
	
	
	/**
	 * Displays only the full names inside the string array
	 * @param getString The string inserted from the user
	 * @return none
	 */
	public static void displayFullNames ( String getString ) 
	{
		String[] wordsList = getString.split(","); // separating the user strings into arrays of words
		for ( int i = 0; i < wordsList.length; i++ ) 
		{
			// checks if name contains least one space
			if ( wordsList[i].contains(" ")) 
			{
				System.out.println(wordsList[i]);
			}// end of condition
			
		}// end of for loop
		
	}// end of displayFullNames method
	
	
	/**
	 * Displays only the single names
	 * @param getString The string inserted from the user
	 * @return none
	 */
	public static void displaySingleNames ( String getString ) 
	{
		String[] wordsList = getString.split(","); // separating the user strings into arrays of words
		for ( int i = 0; i < wordsList.length; i++ ) 
		{
			// checks if name does not contain a space
			if ( !wordsList[i].contains(" ")) 
			{
				System.out.println(wordsList[i]);
			}// end of condition
			
		}// end of for loop
		
	}// end of displaySinlgeNames method
	
	
	/**
	 * Displays the number of names, the total letter count, the average length of the given names,
	 * the shortest name, the longest name, and finally the population standard deviation of the name lengths
	 * @param getString The string inserted from the user
	 * @return none 
	 */
	public static void displayNameStatistics ( String getString ) 
	{
		int numNames       = 0;
		int numLetters     = 0;
		double avgLenNames = 0.0;
		double popuStandardDevation = 0.0;
		double sumSquaredDiffs = 0.0;
		String[] wordList = getString.split(","); // separating the user strings into arrays of words
		String shortName   = wordList[0]; // initializing shortNmae to the first name of world list
		String longName    = wordList[0]; // initializing longNmae to the first name of world list
		
		numNames = wordList.length; // statement for the number of names inside the string
		
		System.out.println("Name Count: " + numNames); // displaying the name counts

		for ( int i = 0; i < wordList.length; i++ ) 
		{
			String cleanedName = wordList[i].replace(" ", ""); // removing name's extra white space
			for ( int j = 0; j < cleanedName.length(); j++) 
			{
				numLetters++;
			} // end of inner loop
			
			
			// condition to check if shortName has shortest length than the rest
			if ( ( i != 0) && shortName.length() > wordList[i].replace(" ", "").length() ) 
			{
				shortName = wordList[i];
			}// end of condition
			
			
			// condition to check if longName has the longest length than the rest
			if ( ( i != 0) && longName.length() < wordList[i].replace(" ", "").length() ) 
			{
				longName = wordList[i];
			}// end of condition
			
			
		}// end of outer for loop
		
		avgLenNames =  (double) numLetters / numNames ; // calculating the average length of names
		
		
		//loop to calculate the standard deviation
		for ( int i = 0; i < wordList.length; i++ ) 
		{
			int nameLength = wordList[i].replace(" ", "").length(); // exclude spaces
		    sumSquaredDiffs += Math.pow(nameLength - avgLenNames, 2);
		    
		} // end of for loop
		
		popuStandardDevation = Math.sqrt( sumSquaredDiffs / numNames ); // calculating the standard deviation
		
		System.out.println("Letter Count Total: " + numLetters); // displaying the total total number of the letters
		System.out.printf("Avg Name Length: %.2f\n" , avgLenNames );	// displaying the average name length
		System.out.println("Shortest Name: " + shortName);     // displaying the shortest name
		System.out.println("Longest Name: " + longName);      // displaying the longest name
		System.out.printf("Population Standard Deviation: %.2f\n", popuStandardDevation); // displaying the standard deviation
		
	}// end of displayNameStatics method
	
	
	/**
	 * Displays names with an even length
	 * @param getString The string inserted from the user
	 * @return none 
	 */
	public static void displayEvenLengthNames ( String getString ) 
	{
		String[] wordList = getString.split(","); // separating the user strings into arrays of words
		for ( int i = 0; i < wordList.length; i++ ) 
		{
			String cleanedName = wordList[i].replace(" ", ""); // removing name's extra white space
			if ( cleanedName.length() % 2 == 0 ) 
			{
				System.out.println(wordList[i]);
			} // end of condition
			
		}// end of for loop
				
	} // end of displayEvenLengthNames method
	
	
	/**
	 * Displays names with an odd length
	 * @param getString The string inserted from the user
	 * @return none 
	 */
	public static void displayOddLengthNames ( String getString ) 
	{
		String[] wordList = getString.split(","); // separating the user strings into arrays of words
		for ( int i = 0; i < wordList.length; i++ ) 
		{
			String cleanedName = wordList[i].replace(" ", ""); // removing name's extra white space
			if ( cleanedName.length() % 2 == 1 ) 
			{
				System.out.println(wordList[i]);
			} // end of condition
			
		}// end of for loop
				
	} // end of displayOddLengthNames method
	
	
	/**
	 * Displays any name that is not capitalized 
	 * @param getString The string inserted from the user
	 * @return none 
	 */
	public static void displayNonCapitalizedNames ( String getString ) 
	{
		String[] wordList = getString.split(","); // separating the user strings into arrays of words
		for ( int i = 0; i < wordList.length; i++ ) 
		{
			String[] cleanedStrings = wordList[i].split(" ");
			for ( int j = 0; j < cleanedStrings.length; j++ ) 
			{
				if ( !Character.isUpperCase(cleanedStrings[j].charAt(0)) ) 
				{
					System.out.println(cleanedStrings[j]); // display the non capitalized name
				} // end of condition
			
			}// end of inner loop
			
		}// end of for loop
				
	} // end of displayOddLengthNames method
	
	
	/**
	 * Displays the name that occurs the most
	 * @param inputString The string inserted from the user
	 * @return none 
	 */
	public static void displayMostFrequentName ( String inputString ) 
	{
		int maxCount = 1;
		String[] nameList = inputString.split(",");
		String mostFrequentName = "";
		
		for ( int i = 0; i < nameList.length; i++ ) 
		{
			String firstName = nameList[i].toLowerCase();
			int count = 0;
			
			for ( int j = 0; j < nameList.length; j++ ) 
			{
				String secondName = nameList[j].toLowerCase();
				if ( firstName.equals(secondName) ) 
				{
					count++;
				} // end of condition
				
				if ( count > maxCount ) 
				{
					maxCount = count;
					mostFrequentName = nameList[i];
				} // end of condition
				
			} // end of inner for loop
			
		}// end of outer for loop
		
		if ( maxCount == 1 ) 
		{
			System.out.println("No Most Frequent Name");
		} 
		else 
		{
			System.out.println("Most Frequent Name: " + mostFrequentName);
		} // end of condition
		
	} // end of displayMostFrequentName method
	
	
	/**
	 * Creates a new list of names that replaces the previous lists if any 
	 * @param in - the scanner object
	 * @return String - returns the line of string
	 */
	public static String enterNewList ( Scanner in ) 
	{
		System.out.println("Enter List of Names Separated by Commas: ");
		String takeString = in.nextLine(); // Taking the string from the user
		System.out.println(); // print a new line
		
		return takeString;
	} // end of enterNewList method
	
	
} // end of class