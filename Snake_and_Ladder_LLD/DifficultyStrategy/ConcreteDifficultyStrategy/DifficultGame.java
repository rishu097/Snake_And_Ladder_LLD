package DifficultyStrategy.ConcreteDifficultyStrategy;

import DifficultyStrategy.DifficultyStrategy;
import Entity.Board;
import Entity.Cell;
import Entity.GameObject;

import java.util.Random;

import static java.util.Collections.swap;

public class DifficultGame extends DifficultyStrategy {

    @Override
    public void populate(Board board){
        //Populate 10 snakes and 2 ladders
        populate(10,board,true);
        populate(2,board,false);
    }
}
