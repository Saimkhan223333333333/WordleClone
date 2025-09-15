package wordle_clone;

import java.util.Scanner; //import scanner so we can read user inputs

public class Main { // main class 

	public static void main(String[] args) { //starts here
		//final means cant change later on
		final String secret = "apple"; //secret word keeps lowercase and 5 letters
		final int MAX_TRIES = 6; //wordle also has 6 tries
		
		Scanner sc = new Scanner(System.in); //make a scanner read inputs
		
		System.out.println("=== WORDLE GAME ==="); //title
		System.out.println("Guess the 5 letter word. You have " + MAX_TRIES + " tries.\n");
		
		int tries = 0; // count how many guesse the player used
		
		//loop runs till player run out of tries
		while (tries < MAX_TRIES) {
			System.out.print("Try " + (tries + 1) + "/" + MAX_TRIES + " > ");
			String guess = sc.nextLine().trim().toLowerCase(); //read inputs clean space in lowercase
			
			//check input is exactly 5 letters
			if (guess.length() != 5 || !guess.chars().allMatch(Character::isLetter)) {
			//checks how many letters user typed and compare if is equal to 5 or no
				//looks at number one by one
				//is letter checks if a chracter is between a-z
				//allmatch = returns true only if every chracter passes test
				System.out.println("please enter exactly 5 letters.");
				continue; //skip to next loop dont count this as a try
			}
			
		
				
						
			}
			
		}
		
		
	

}
