package Tic_tac_to;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class TicTacToeGame {

    private Deque<players> playersQueue;
    Bord gameBoard;
    players winner;

    public void initializeGame() {

        playersQueue = new LinkedList<>();

        playingpicesX crossPiece = new playingpicesX();
        playingpicesO noughtsPiece = new playingpicesO();

        players player1 = new players("Player1", crossPiece);
        players player2 = new players("Player2", noughtsPiece);

        playersQueue.add(player1);
        playersQueue.add(player2);

        // 3x3 board (change to 4 if you want 4x4)
        gameBoard = new Bord(3);
    }

    public GameStatus startGame() {

        GameStatus status = GameStatus.IN_PROGRESS;
        boolean noWinner = true;

        Scanner inputScanner = new Scanner(System.in);

        while (noWinner) {

            players currentPlayer = playersQueue.removeFirst();

            gameBoard.printBoard();

            List<List<Integer>> freeSpaces = gameBoard.getFreeCells();
            if (freeSpaces.isEmpty()) {
                status = GameStatus.DRAW;
                break;
            }

            System.out.print("Player: " + currentPlayer.name +
                    " - Please enter row and column (e.g. 0,2): ");

            String s = inputScanner.nextLine().trim();
            String[] values = s.split(",");

            if (values.length != 2) {
                System.out.println("Invalid input format, try again!");
                playersQueue.addFirst(currentPlayer);
                continue;
            }

            int inputRow;
            int inputColumn;
            try {
                inputRow = Integer.parseInt(values[0].trim());
                inputColumn = Integer.parseInt(values[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again!");
                playersQueue.addFirst(currentPlayer);
                continue;
            }

            if (inputRow < 0 || inputRow >= gameBoard.size ||
                    inputColumn < 0 || inputColumn >= gameBoard.size) {
                System.out.println("Row/Column out of range, try again!");
                playersQueue.addFirst(currentPlayer);
                continue;
            }

            boolean validMove = gameBoard.addPices(inputRow, inputColumn, currentPlayer.playingPiece);
            if (!validMove) {
                System.out.println("Incorrect position chosen, try again!");
                playersQueue.addFirst(currentPlayer);
                continue;
            }

            playersQueue.addLast(currentPlayer);

            boolean isWinner = checkForWinner(inputRow, inputColumn, currentPlayer.playingPiece.pieceType);
            if (isWinner) {
                gameBoard.printBoard();
                winner = currentPlayer;
                status = GameStatus.WIN;
                noWinner = false;
            }
        }

        // inputScanner.close(); // optional, you can leave open for simple console apps
        return status;
    }

    public boolean checkForWinner(int row, int column, PieceType pieceType) {

        boolean rowMatch = true;
        boolean columnMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        // Check Row
        for (int i = 0; i < gameBoard.size; i++) {
            if (gameBoard.board[row][i] == null ||
                    gameBoard.board[row][i].pieceType != pieceType) {
                rowMatch = false;
                break;
            }
        }

        // Check Column
        for (int i = 0; i < gameBoard.size; i++) {
            if (gameBoard.board[i][column] == null ||
                    gameBoard.board[i][column].pieceType != pieceType) {
                columnMatch = false;
                break;
            }
        }

        // Check Diagonal
        for (int i = 0; i < gameBoard.size; i++) {
            if (gameBoard.board[i][i] == null ||
                    gameBoard.board[i][i].pieceType != pieceType) {
                diagonalMatch = false;
                break;
            }
        }

        // Check Anti-diagonal
        for (int i = 0, j = gameBoard.size - 1; i < gameBoard.size; i++, j--) {
            if (gameBoard.board[i][j] == null ||
                    gameBoard.board[i][j].pieceType != pieceType) {
                antiDiagonalMatch = false;
                break;
            }
        }

        return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;
    }

    public players getWinner() {
        return winner;
    }
}
