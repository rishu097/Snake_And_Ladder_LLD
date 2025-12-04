package Entity;

import PlayerFactory.Player;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private Cell[] Cells;
    int boardSize;
    public Board(int boardSize){
        this.boardSize = boardSize;
        Cells = new Cell[boardSize];
        for(int i = 0; i < boardSize; i++){
            Cells[i] = new Cell(i);
        }
    }

    public int getBoardSize(){
        return boardSize;
    }
    public Cell getCell(int ind){
        return Cells[ind];
    }
    public void printBoard(Board board) {

        int size = (int) Math.sqrt(board.getBoardSize()); // 10 for 10x10
        int count = 0;

        for (int row = size - 1; row >= 0; row--) {
            if ((size - 1 - row) % 2 == 0) {
                // left to right
                for (int col = 0; col < size; col++) {
                    printCell(count,board);
                    count++;
                }
            } else {
                // right to left
                int start = count + size - 1;
                for (int col = 0; col < size; col++) {
                    printCell(start--,board);
                }
                count += size;
            }
            System.out.println();
        }
    }
    // helper method
    private void printCell(int index,Board board) {
        Cell cell = board.getCell(index);
        List<String> contents = new ArrayList<>();

        // 1️⃣ Add Snake or Ladder

        if (cell.isGameObjectPresent() && cell.getGameObject() != null) {
            switch (cell.getGameObject().getObjectType()) {
                case SNAKE -> contents.add("S");
                case LADDER -> contents.add("L");
            }
        }

        // 2️⃣ Add players first letters
        if (!cell.getPlayers().isEmpty()) {
            for (Player p : cell.getPlayers()) {
                contents.add(p.getPlayerName().substring(0,1)); // first letter
            }
        }

        // 3️⃣ If nothing, print cell number
        if (contents.isEmpty()) {
            System.out.printf("%-5d", index);
        } else {
            System.out.printf("%-5s", String.join(",", contents));
        }
    }
}
