package Tic_tac_to;

import java.util.ArrayList;
import java.util.List;

public class Bord {

    int size;
    public playingpices[][] board;

    public Bord(int size) {
        this.size = size;
        board = new playingpices[size][size];
    }

    // x = row, y = column
    public boolean addPices(int x, int y, playingpices pices) {
        if (board[x][y] == null) {
            board[x][y] = pices;
            return true;
        }
        return false;
    }

    // returns list of [row, col]
    public List<List<Integer>> getFreeCells() {
        List<List<Integer>> freeCells = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    List<Integer> cell = new ArrayList<>();
                    cell.add(i); // row
                    cell.add(j); // col
                    freeCells.add(cell);
                }
            }
        }
        return freeCells;
    }

    public void printBoard() {
        System.out.println("Current Board:");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != null) {
                    System.out.print(" " + board[i][j].pieceType.name() + " ");
                } else {
                    System.out.print("   ");
                }
                if (j < size - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();

            if (i < size - 1) {
                // this looks nice for 3x3
                System.out.println("---+---+---");
            }
        }
    }
}
