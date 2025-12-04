package State;

import State.ConcreteState.InProgressState;

public class GameContext {
    private GameState gameState;
    public GameContext() {
        this.gameState = new InProgressState();
    }

    public void setState(GameState gameState) {
        this.gameState = gameState;
    }
    public void setNextState(GameContext gameContext) {
        gameState.setNextState(gameContext);
    }
    public GameState getGameState() {
        return gameState;
    }
}
