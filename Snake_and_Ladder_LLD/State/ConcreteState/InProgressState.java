package State.ConcreteState;

import State.GameContext;
import State.GameState;

public class InProgressState implements GameState {

    @Override
    public void setNextState(GameContext  gameContext) {
        gameContext.setState(new HasWonState());
    }
}
