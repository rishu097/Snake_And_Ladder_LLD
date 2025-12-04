package Entity;

import CommonEnum.GameObjectType;

public class GameObject {
    private int start;
    private int end;
    private boolean isSnake;

    public  GameObject(int start, int end,boolean isSnake) {
        this.start = start;
        this.end = end;
        this.isSnake = isSnake;
    }
    public GameObjectType getObjectType(){
        if(isSnake){
            return GameObjectType.SNAKE;
        }
        else{
            return GameObjectType.LADDER;
        }
    }

    public int getStart() {
        return start;
    }
    public int getEnd() {
        return end;
    }
    public boolean isSnake() {
        return isSnake;
    }

}
