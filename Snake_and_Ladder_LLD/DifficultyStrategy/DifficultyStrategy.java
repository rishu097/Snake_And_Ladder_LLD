package DifficultyStrategy;

import Entity.Board;
import Entity.Cell;
import Entity.GameObject;

import java.util.Random;

public abstract class DifficultyStrategy {

    public abstract void populate(Board board);
    protected void populate(int cnt,Board board,boolean isSnake) {
        Random rand = new Random();
        int boardSize = board.getBoardSize();
        int gameObjectCnt = 0;
        while(gameObjectCnt<cnt){
            int start = rand.nextInt(boardSize-1)+1;
            int end = rand.nextInt(boardSize-1)+1;
            //Swapping here
            if(start>end){

                int temp = start;
                start = end;
                end = temp;
            }

            Cell startCell = board.getCell(start);
            Cell endCell = board.getCell(end);
            if(startCell.getStartorEndPresnt() || endCell.getStartorEndPresnt()){
                continue;
            }
            else{

                startCell.setStartorEndPresnt();
                endCell.setStartorEndPresnt();
                GameObject gameObject = new GameObject(start,end,isSnake);
                if(isSnake) {
                    endCell.setGameObjectPresent();
                    endCell.setGameObject(gameObject);
                }
                else {
                    startCell.setGameObjectPresent();
                    startCell.setGameObject(gameObject);
                }
            }
            gameObjectCnt++;
        }
    }
}
