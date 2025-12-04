package DiceFactory;

import CommonEnum.DiceType;
import DiceFactory.ConcreteDice.EightSided;
import DiceFactory.ConcreteDice.SixSided;
import DiceFactory.ConcreteDice.TenSided;

public class DiceFactory {

    public static Dice getDice(DiceType diceType){
        switch(diceType){
            case SIX:
                return new SixSided();
            case EIGHT:
                return new EightSided();
            case TEN:
                return new TenSided();
            default:
                throw new IllegalArgumentException("Invalid dice type");
        }
    }
}
