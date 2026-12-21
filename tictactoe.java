import java.util.Scanner;
public class tictactoe {
    public static void main(String[] args) {
        char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
        char turn = 'X';
        Scanner sc = new Scanner(System.in);
        for (int moves = 0; moves < 9; moves++) {
            
            System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
            System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
            System.out.println(board[6] + " | " + board[7] + " | " + board[8]);        
            System.out.print("Player " + turn + ", pick a number (1-9): ");
            int slot = sc.nextInt() - 1;

            if (slot < 0 || slot > 8 || board[slot] == 'X' || board[slot] == 'O') {
                System.out.println("Invalid spot! Try again.");
                moves--; 
                continue;
            }

            board[slot] = turn;
            
            if ((board[0] == turn && board[1] == turn && board[2] == turn) ||
                (board[3] == turn && board[4] == turn && board[5] == turn) ||
                (board[6] == turn && board[7] == turn && board[8] == turn) ||
                (board[0] == turn && board[3] == turn && board[6] == turn) ||
                (board[1] == turn && board[4] == turn && board[7] == turn) ||
                (board[2] == turn && board[5] == turn && board[8] == turn) ||
                (board[0] == turn && board[4] == turn && board[8] == turn) ||
                (board[2] == turn && board[4] == turn && board[6] == turn)) {
                System.out.println("Player " + turn + " wins!");
                sc.close();
                return;
            }
            turn = (turn == 'X') ? 'O' : 'X';
        }
        System.out.println("It's a draw!");
        sc.close();
    }
}


