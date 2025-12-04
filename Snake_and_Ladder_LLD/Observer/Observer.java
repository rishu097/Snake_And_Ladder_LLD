package Observer;

import Entity.Cell;
import PlayerFactory.Player;

public interface Observer {
    void updateGameObjectFound(Cell nextCell, Player currentPlayer);
    void updateWin(Player currentPlayer);
    void updateMovement(Player currentPlayer);
}
