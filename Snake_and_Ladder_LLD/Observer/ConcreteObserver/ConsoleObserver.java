package Observer.ConcreteObserver;

import Entity.Cell;
import Observer.Observer;
import PlayerFactory.Player;

import javax.management.ObjectName;

public class ConsoleObserver implements Observer {

    @Override
    public void updateGameObjectFound(Cell nextCell, Player currentPlayer) {
        System.out.println("Upadting on Console:");
        if(nextCell.getGameObject().isSnake()){
            System.out.println(currentPlayer.getPlayerName()+" Was bitten by Snake at "+nextCell.getIndex() + " and he moved to "+nextCell.getGameObject().getEnd());
        }
        else{
            System.out.println(currentPlayer.getPlayerName()+" Found a Ladder at "+nextCell.getIndex() + " and he moved to "+nextCell.getGameObject().getEnd());
        }
    }
    @Override
    public void updateWin(Player currentPlayer) {
        System.out.println("Upadting on Console:");
        System.out.println("Game Over!! "+currentPlayer.getPlayerName()+" Won the Game");
    }

    @Override
    public void updateMovement(Player currentPlayer) {
        System.out.println("Upadting on Console:");
        System.out.println("Player " + currentPlayer.getPlayerName() + " has moved to Position : "+currentPlayer.getCurrentCell().getIndex());
    }
}
