package WinningStrategy.ConcreteWinningStrategy;

import DiceFactory.Dice;
import WinningStrategy.WinningStrategy;

public class StandardStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(){
        return true;
    }
}
