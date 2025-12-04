package PlayerFactory.ConcretePlayer;

import DiceFactory.Dice;
import Entity.Cell;
import PlayerFactory.Player;

import java.util.Scanner;

public class HumanPlayer extends Player {
    public HumanPlayer(String playerName, Cell startPosition) {
        super(playerName,startPosition);
    }

    @Override
    public int makeMove(Dice dice){
        System.out.println("Enter 1 to roll Dice:");
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        return dice.rollDice();

    }
}
