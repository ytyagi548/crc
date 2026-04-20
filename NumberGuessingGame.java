import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
     
        int gamesPlayed = 0;
        int gamesWon = 0;
        boolean playAgain = true;
        
        System.out.println("========================================");
        System.out.println("  Welcome to the Number Guessing Game!  ");
        System.out.println("========================================");
        
        
        while (playAgain) {
            System.out.println("\n--- New Game ---");
            
            
            int maxAttempts = selectDifficulty(scanner);
            
       
            int numberToGuess = random.nextInt(100) + 1;
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false; 
            
            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it.");
            
          
            while (attemptsLeft > 0 && !guessedCorrectly) {
                System.out.print("\nEnter your guess: ");
                
                int guess = 0;
           
                try {
                    guess = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.next(); 
                    continue; 
                }
                
                
                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue; 
                }
                
        
                attemptsLeft--;
                
           
                if (guess == numberToGuess) {
                    System.out.println("Congratulations! You guessed the number in " + (maxAttempts - attemptsLeft) + " attempts.");
                    guessedCorrectly = true;
                    gamesWon++; 
                } else if (guess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                    if (attemptsLeft > 0) {
                        System.out.println("Attempts remaining: " + attemptsLeft);
                    }
                } else {
                    System.out.println("Too high! Try again.");
                    if (attemptsLeft > 0) {
                        System.out.println("Attempts remaining: " + attemptsLeft);
                    }
                }
            }
            
          
            if (!guessedCorrectly) {
                System.out.println("\nGame Over! You've run out of attempts.");
                System.out.println("The correct number was: " + numberToGuess);
            }
            
           
            gamesPlayed++;
            
           
            System.out.println("\n=== Scoreboard ===");
            System.out.println("Games Played: " + gamesPlayed);
            System.out.println("Games Won: " + gamesWon);
            
           
            System.out.print("\nDo you want to play again? (yes/no): ");
            String playAgainInput = scanner.next().toLowerCase();
            
            playAgain = playAgainInput.equals("yes") || playAgainInput.equals("y");
        }
        
        System.out.println("\nThanks for playing! Final Score - Played: " + gamesPlayed + ", Won: " + gamesWon);
      
        scanner.close(); 
    }
    
    
    private static int selectDifficulty(Scanner scanner) {
        while (true) {
            System.out.println("Select Difficulty Level:");
            System.out.println("1. Easy (10 attempts)");
            System.out.println("2. Medium (7 attempts)");
            System.out.println("3. Hard (5 attempts)");
            System.out.print("Enter your choice (1-3): ");
            
            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1: return 10;
                    case 2: return 7;
                    case 3: return 5;
                    default: System.out.println("Invalid choice. Please select 1, 2, or 3.\n");
                }
            } catch (InputMismatchException e) {
               
                System.out.println("Invalid input! Please enter a number.\n");
                scanner.next(); 
            }
        }
    }
}
