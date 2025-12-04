package DifficultyStrategy.ConcreteDifficultyStrategy;

import DifficultyStrategy.DifficultyStrategy;
import Entity.Board;

public class EasyGame extends DifficultyStrategy {

    @Override
    public void populate(Board board){
        //Populate 5 snakes and 5 ladders
        populate(2,board,true);
        populate(8,board,false);
    }
}


