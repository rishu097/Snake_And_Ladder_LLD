package PlayerFactory;

import CommonEnum.PlayerType;
import Entity.Cell;
import PlayerFactory.ConcretePlayer.AiPlayer;
import PlayerFactory.ConcretePlayer.HumanPlayer;

public class PlayerFactory {

    public static Player getPlayer(String playerName, PlayerType playerType, Cell startPosition){
        switch (playerType){
            case AI:
                return new AiPlayer(playerName,startPosition);
            case HUMAN:
                return new HumanPlayer(playerName,startPosition);
            default:
                throw new IllegalArgumentException("Invalid player type");
        }
    }
}
