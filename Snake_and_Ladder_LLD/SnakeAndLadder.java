import CommonEnum.DiceType;
import CommonEnum.PlayerType;
import DiceFactory.Dice;
import DiceFactory.DiceFactory;
import DifficultyStrategy.DifficultyStrategy;
import Entity.Board;
import Entity.Cell;
import Entity.GameObject;
import Observer.ConcreteObserver.ConsoleObserver;
import Observer.Subject;
import PlayerFactory.Player;
import PlayerFactory.PlayerFactory;
import State.ConcreteState.InProgressState;
import State.GameContext;

import java.util.LinkedList;
import java.util.Queue;

public class SnakeAndLadder extends Subject {
    private Board board;
    private Queue<Player> players;
    private int numberOfPlayers;
    private Dice dice;
    private int boardSize;
    private DifficultyStrategy difficultyStrategy;
    private GameContext gameContext;
    public SnakeAndLadder(int boardSize, int numberOfPlayers, DiceType diceType,DifficultyStrategy difficultyStrategy) {
        this.boardSize = boardSize;
        this.board = new Board(boardSize);
        this.numberOfPlayers = numberOfPlayers;
        this.players = new LinkedList<>();
        this.dice = DiceFactory.getDice(diceType);
        this.difficultyStrategy = difficultyStrategy;
        difficultyStrategy.populate(board);
        this.gameContext = new GameContext();
        addObserver(new ConsoleObserver());
    }

    public void addPlayer(String playerName, PlayerType playerType){
        players.add(PlayerFactory.getPlayer(playerName, playerType,board.getCell(0)));
    }
    public void play(){
        board.printBoard(this.board);
        while(gameContext.getGameState() instanceof InProgressState){
            Player currentPlayer = players.peek();
            int moves = currentPlayer.makeMove(dice);
            System.out.println("Dice Output: "+moves);
            Cell currentCell = currentPlayer.getCurrentCell();
            currentCell.removePlayer(currentPlayer);
            int currentInd = currentCell.getIndex();
            int nextIndex = currentInd + moves;
            if(nextIndex>boardSize){
                System.out.println("Can't make the move Please move next Time");
                continue;
            }
            if(nextIndex==boardSize){
                gameContext.setNextState(this.gameContext);
                notifyObserversWin(currentPlayer);
            }
            else{
                Cell nextCell = board.getCell(nextIndex);
                if(nextCell.isGameObjectPresent()){
                    notifyObserversGameObjectFound(nextCell,currentPlayer);
                    GameObject gameObject = nextCell.getGameObject();
                    int end = gameObject.getEnd();
                    nextCell = board.getCell(end);
                }
                currentPlayer.setCurrentCell(nextCell);
                nextCell.addPlayer(currentPlayer);
            }
            notifyObserversMovement(currentPlayer);


            players.poll();
            players.add(currentPlayer);
            board.printBoard(this.board);

        }
    }
}
