package PlayerFactory;

import DiceFactory.Dice;
import Entity.Cell;

public abstract class Player {
    protected String PlayerName;
    protected Cell currentCell;
    public Player(String PlayerName,Cell currentCell) {
        this.PlayerName = PlayerName;
        this.currentCell = currentCell;
        currentCell.addPlayer(this);
    }
    public abstract int makeMove(Dice dice);
    public Cell getCurrentCell(){
        return currentCell;
    }
    public void setCurrentCell(Cell currentCell){
        this.currentCell = currentCell;
    }
    public String getPlayerName() {
        return PlayerName;
    }
}
