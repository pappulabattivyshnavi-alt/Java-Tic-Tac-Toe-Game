import java.util.Scanner;

public class TicTacToe {
    static char[] board = {
        '1','2','3','4','5','6','7','8','9'
    };

    static void display() {
        for (int i = 0; i < 9; i++) {
            System.out.print(board[i] + " ");
            if (i % 3 == 2)
                System.out.println();
        }
    }

    static boolean win(char p) {
        int[][] lines = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };

        for (int[] l : lines) {
            if (board[l[0]] == p &&
                board[l[1]] == p &&
                board[l[2]] == p)
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char player = 'X';
        int moves = 0;

        while (moves < 9) {
            display();
            System.out.print("Player " + player
                + ", enter position: ");
            int pos = sc.nextInt() - 1;

            if (pos < 0 || pos >= 9 ||
                board[pos] == 'X' || board[pos] == 'O') {
                System.out.println("Invalid position!");
                continue;
            }

            board[pos] = player;
            moves++;

            if (win(player)) {
                display();
                System.out.println("Player " + player + " wins!");
                sc.close();
                return;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        System.out.println("Game Draw!");
        sc.close();
    }
}
