package Observer;

import Entity.Cell;
import PlayerFactory.Player;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private List<Observer> observers;
    public Subject(){
        observers = new ArrayList<Observer>();
    }

    public void addObserver(Observer observer){
        observers.add(observer);
    }

    public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    public void notifyObserversGameObjectFound(Cell nextCell, Player currentPlayer){
        for(Observer observer:observers){
            observer.updateGameObjectFound(nextCell,currentPlayer);
        }
    }
    public void notifyObserversWin(Player currentPlayer){
        for(Observer observer:observers){
            observer.updateWin(currentPlayer);
        }
    }
    public void notifyObserversMovement(Player currentPlayer){
        for(Observer observer:observers){
            observer.updateMovement(currentPlayer);
        }
    }
}
