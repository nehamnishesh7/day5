import java.util.Scanner;

public class BattleArenaWinner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Player 1 score: ");
        int score1 = scanner.nextInt();
        
        System.out.print("Enter Player 2 score: ");
        int score2 = scanner.nextInt();
        
        String result = determineWinner(score1, score2);
        System.out.println(result);
        
        scanner.close();
    }

    public static String determineWinner(int player1Score, int player2Score) {
        if (player1Score > player2Score) {
            return "Player 1 Wins";
        } else if (player2Score > player1Score) {
            return "Player 2 Wins";
        } else {
            return "Match Draw";
        }
    }
}