package DifficultyStrategy.ConcreteDifficultyStrategy;

import DifficultyStrategy.DifficultyStrategy;
import Entity.Board;

public class MediumGame extends DifficultyStrategy {
    @Override
    public void populate(Board board){
        //Poulate 2 snakes and 8 Ladders
        populate(2,board,true);
        populate(8,board,false);
    }
}
