//Gracie Bergmann

import java.util.Scanner;
import java.util.Random;
public class Homework3 {
	public static final int MAX = 3; //number of moves
	//0 = rock
	//1=paper
	//2=scissors
	static Scanner key = new Scanner(System.in);
	static Random r = new Random();
	public static String moveName(int move) 
	{
		if(move==0)
		{
			return "rock";
		}
		else if(move ==1)
		{
			return "paper";
		}
		else
		{
			return "scissors";
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		boolean playAgain = true;	
				
		System.out.println("Welcome to rock, paper, scissors! \nRules are simple, rock beats scissor, scissor beats paper, and paper beats rock. Good Luck!");
		
		
		while(playAgain)//will loop until user enters no

		{
			int playerScore = 0;
			int computerScore=0;
			
			//playing 3 rounds
			for(int i =1; i <=3; i++) //plays exactly 3 rounds
			{
				System.out.println("Round " +i+ "! \nEnter \"rock\" \"paper\", or \"scissors\"!" );
				String userChoice = key.nextLine();
				int computerOut = r.nextInt(MAX);
				String computerChoice = moveName(computerOut);
				System.out.println("I chose: "+computerChoice);
			
					if(userChoice.equalsIgnoreCase(computerChoice))
					{
						System.out.println("Its a draw! No points this round!");
					}
					else if((userChoice.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("scissors")) || 
					(userChoice.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("rock")) ||
					(userChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("paper")))
					{
						System.out.println("You win the round!");
						playerScore++; //gives player point
					}
					else if((userChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("rock")) || 
					(userChoice.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("paper")) ||
					(userChoice.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("scissors")))
					{
						System.out.println("I win the round!");
						computerScore++; //give computer point
					}
					else
					{
						System.out.println("Invalid input! I win this round!"); //lets computer win when input is invalid
						computerScore++;  //gives computer point
					}
			}
	
			//determining final scores and winner
		System.out.println("FINAL SCORES: \nPlayer: "+playerScore+"\nComputer: "+computerScore);
		if(playerScore>computerScore)//decides overall winner
		{
			System.out.println("YOU WIN!");
		}
		else if(computerScore>playerScore)
		{
			System.out.println("I win!");
		}
		else
		{
			System.out.println("It's a tie!");
		}
		System.out.println("Play Again? \nEnter \"Yes\" or \"No\""); //lets player choose to play again or not
		String response=key.nextLine();
		if(response.equalsIgnoreCase("Yes"))
		{
		playAgain = true;
		//starts game again
		}
		if(response.equalsIgnoreCase("No"))
		{
			playAgain=false;
			System.out.println("Thanks for playing!");
			System.exit(0);
			//exits game
			
		}	
		
		}

	}

}
