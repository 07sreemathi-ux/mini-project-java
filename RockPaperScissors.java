import java.util.Scanner;
import java.util.Random;
public class RockPaperScissors {
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    static int getcomplexchoice() {
        return random.nextInt(3) + 1;
    }
    static void displaychoice(int player, int computer) {
        String p = "";
        String c = "";
        if (player == 1){
            p = "Rock";
        }
        else if (player == 2){
            p = "Paper";
        }
        else{
            p = "Scissors";
        }
        if (computer == 1){
            c = "Rock";
        }
        else if (computer == 2){
            c = "Paper";
        }
        else{
            c = "Scissors";
        }
        System.out.println("Player choice: " + p);
        System.out.println("Computer choice: " + c);
    }
    static void checkwinner(int player, int computer) {
        if (player == computer) {
            System.out.println("Match Draw!");
        }
        else if ((player == 1 && computer == 3) ||(player == 2 && computer == 1) ||(player == 3 && computer == 2)) {
            System.out.println("Player Wins!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }
    static void startgame() {
        int player, computer;
        System.out.println("ROCK PAPER SCISSORS");
        while (true) {
            System.out.println("\n1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            player = sc.nextInt();
            if (player == 4) {
                System.out.println("Game Over!");
                break;
            }
            if (player < 1 || player > 4) {
                System.out.println("Invalid Choice!");
                continue;
            }
            computer = getcomplexchoice();
            displaychoice(player, computer);
            checkwinner(player, computer);
        }
    }
    public static void main(String[] args) {
        startgame();
        sc.close();
    }
}


