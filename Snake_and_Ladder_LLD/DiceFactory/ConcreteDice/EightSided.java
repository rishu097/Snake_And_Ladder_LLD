package DiceFactory.ConcreteDice;

import DiceFactory.Dice;

import java.util.Random;

public class EightSided extends Dice {


    public EightSided() {
        this.numberOfFace = 8;
    }
    @Override
    public int rollDice() {
        Random rand = new Random();
        return rand.nextInt(8) + 1;
    }
}
