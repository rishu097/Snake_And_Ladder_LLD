package Entity;

import PlayerFactory.Player;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    private boolean isGameObjectPresent;
    private boolean isPlayerPresent;
    private GameObject gameObject;
    private int index;
    private List<Player> players;
    private boolean startOrEndPresent;
    public void setPlayerPresent(boolean playerPresent) {}
    public Cell(int index){
        isGameObjectPresent = false;
        isPlayerPresent = false;
        gameObject = null;
        this.players = new ArrayList<Player>();
        this.index = index;
        this.startOrEndPresent = false;
    }
    public void setStartorEndPresnt(){
        this.startOrEndPresent = true;
    }
    public boolean getStartorEndPresnt(){
        return this.startOrEndPresent;
    }
    public List<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player p){
        players.add(p);
    }
    public void removePlayer(Player p){
        players.remove(p);
    }
    public int getIndex() {
        return index;
    }

    public boolean isGameObjectPresent() {
        return isGameObjectPresent;
    }
    public void setGameObjectPresent() {
        isGameObjectPresent = true;
    }
    public boolean isPlayerPresent() {
        return isPlayerPresent;
    }
    public void setPlayerPresent() {
        isPlayerPresent = true;
    }
    public GameObject getGameObject() {
        return gameObject;
    }
    public void setGameObject(GameObject gameObject) {
        this.gameObject = gameObject;
    }
}
