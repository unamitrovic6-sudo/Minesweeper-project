package minesweeper.player;

import minesweeper.model.Board;
import minesweeper.model.Cell;
import minesweeper.model.CellState;
import minesweeper.model.GameOutcome;

import java.util.Random;


public class Player {

    private final Board board;
    private final MyLinkedList moveHistory;
    private final Random random;

    
    public Player(Board board) {
        if (board == null) {
            throw new IllegalArgumentException("Board must not be null.");
        }
        this.board = board;
        this.moveHistory = new MyLinkedList();
        this.random = new Random();
    }

    
    public GameOutcome playTurn() {
        int size = board.getSize();

        
        int row, col;
        do {
            row = random.nextInt(size);
            col = random.nextInt(size);
        } while (board.getCell(row, col).getState() != CellState.HIDDEN);

        
        boolean wasSafe = !board.getCell(row, col).isMine();

        
        board.revealCell(row, col);

        
        moveHistory.insert(new Move(row, col, wasSafe));

        
        return board.getGameState();
    }

    
    public MyLinkedList getMoveHistory() {
        return moveHistory;
    }

    
    public Board getBoard() {
        return board;
    }
}
