
import java.util.ArrayList; 
import java.util.*;
public class Borad{
    int size;
    public playingpices board[][];
    public Borad(int size) {
        this.size = size;
        board=new playingpices[size][size];
    }

    public boolean addPices(playingpices pices,int x,int y){
        if(board[x][y]==null){
            board[x][y]=pices;
            return true;
        }
        return false;
    }
    

    public List<Pair<Integer, Integer>> getFreeCells() {
        List<Pair<Integer, Integer>> freeCells = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    Pair<Integer, Integer> rowColumn = new Pair<>(i, j);
                    freeCells.add(rowColumn);
                }
            }
        }

        return freeCells;
    }

    public void printBoard() {

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != null) {
                    System.out.print(board[i][j].PieceType.name() + "   ");
                } else {
                    System.out.print("    ");

                }
                System.out.print(" | ");
            }
            System.out.println();

        }
    }


}