package State.ConcreteState;

import State.GameContext;
import State.GameState;

public class HasWonState implements GameState {

    @Override
    public void setNextState(GameContext gameContext) {
        gameContext.setState(new InProgressState());
    }
}
