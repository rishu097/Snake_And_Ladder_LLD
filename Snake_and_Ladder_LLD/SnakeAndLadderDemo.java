import CommonEnum.DiceType;
import CommonEnum.PlayerType;
import DifficultyStrategy.ConcreteDifficultyStrategy.DifficultGame;
import DifficultyStrategy.ConcreteDifficultyStrategy.EasyGame;
import DifficultyStrategy.DifficultyStrategy;
import Entity.Board;

public class SnakeAndLadderDemo {
    public static void main(String[] args) {
        SnakeAndLadder snakeAndLadder = new SnakeAndLadder(25,2, DiceType.SIX,new EasyGame());
        snakeAndLadder.addPlayer("Rishu", PlayerType.HUMAN);
        snakeAndLadder.addPlayer("Prince", PlayerType.AI);
        snakeAndLadder.play();



    }
}
