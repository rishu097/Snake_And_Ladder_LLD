package DiceFactory.ConcreteDice;

import DiceFactory.Dice;

import java.util.Random;

public class SixSided extends Dice {
    public SixSided() {
        this.numberOfFace = 8;
    }
    @Override
    public int rollDice() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }
}
