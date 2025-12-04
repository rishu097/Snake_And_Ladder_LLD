package PlayerFactory.ConcretePlayer;

import DiceFactory.Dice;
import Entity.Cell;
import PlayerFactory.Player;

import java.util.Scanner;

public class AiPlayer extends Player {
    public AiPlayer(String playerName, Cell startPosition) {
        super(playerName,startPosition);
    }

    @Override
    public int makeMove(Dice dice){
        return dice.rollDice();

    }
}
