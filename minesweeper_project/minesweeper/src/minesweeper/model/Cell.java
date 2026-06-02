package minesweeper.model;


public class Cell {

    private boolean isMine;
    private CellState state;
    private int adjacentMines;

    
    public Cell() {
        this.isMine = false;
        this.state = CellState.HIDDEN;
        this.adjacentMines = 0;
    }

    

    public boolean isMine() {
        return isMine;
    }

    public CellState getState() {
        return state;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    

    public void setMine(boolean mine) {
        this.isMine = mine;
    }

    public void setState(CellState state) {
        this.state = state;
    }

    public void setAdjacentMines(int adjacentMines) {
        this.adjacentMines = adjacentMines;
    }

    
    public String toString() {
        return "Cell{isMine=" + isMine +
               ", state=" + state +
               ", adjacentMines=" + adjacentMines + "}";
    }
}
