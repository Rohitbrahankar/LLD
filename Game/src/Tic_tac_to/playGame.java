package Tic_tac_to;

public class playGame {
    public static void main(String[] args) {

        TicTacToeGame game = new TicTacToeGame();
        game.initializeGame();

        GameStatus status = game.startGame();

        if (status == GameStatus.WIN) {
            System.out.println("Winner is: " + game.getWinner().name);
        } else {
            System.out.println("Game is a draw!");
        }
    }
}
