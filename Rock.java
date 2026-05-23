import java.util.Random;
import java.util.Scanner;

public class Rock {
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        int userScore = 0;
        int computerScore = 0;

       
        for (int i = 1; i <= 5; i++) {

            System.out.println("\nRound " + i);
            System.out.print("Enter rock, paper, or scissors: ");
            String userChoice = sc.nextLine().toLowerCase();

            String computerChoice = choices[rand.nextInt(3)];
            System.out.println("Computer chose: " + computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            }
            else if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                     (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                     (userChoice.equals("scissors") && computerChoice.equals("paper"))) {

                System.out.println("You win this round!");
                userScore++;
            }
            else if (userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissors")) {

                System.out.println("Computer wins this round!");
                computerScore++;
            }
            else {
                System.out.println("Invalid input! Round skipped.");
            }
        }

        // Final Result
        System.out.println("\nFinal Score:");
        System.out.println("You: " + userScore);
        System.out.println("Computer: " + computerScore);

        if (userScore > computerScore) {
            System.out.println(" You are the overall winner!");
        } 
        else if (computerScore > userScore) {
            System.out.println(" Computer is the overall winner!");
        } 
        else {
            System.out.println(" It's a tie overall!");
        }

        sc.close();
    }
}
