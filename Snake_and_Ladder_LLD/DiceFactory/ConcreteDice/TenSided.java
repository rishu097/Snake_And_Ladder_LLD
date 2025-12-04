package DiceFactory.ConcreteDice;

import DiceFactory.Dice;

import java.util.Random;

public class TenSided extends Dice {
    public TenSided() {
        this.numberOfFace = 8;
    }
    @Override
    public int rollDice() {
        Random rand = new Random();
        return rand.nextInt(10) + 1;
    }
}
