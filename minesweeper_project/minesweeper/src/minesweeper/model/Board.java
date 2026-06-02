package minesweeper.model;

import minesweeper.datastructures.CoordinateQueue;
import java.util.Random;


public class Board {

    
    private static final int[] DX = {-1, -1, -1,  0,  0,  1,  1,  1};
    private static final int[] DY = {-1,  0,  1, -1,  1, -1,  0,  1};

    private final int size;
    private final int numMines;
    private final Cell[][] grid;

    
    public Board(int size, int numMines) {
        if (size <= 0) {
            throw new IllegalArgumentException(
                "Board size must be a positive integer, but was: " + size);
        }
        if (numMines < 0 || numMines >= size * size) {
            throw new IllegalArgumentException(
                "numMines must be >= 0 and < " + (size * size) +
                ", but was: " + numMines);
        }

        this.size = size;
        this.numMines = numMines;
        this.grid = new Cell[size][size];

        initializeGrid();
        placeMines();
        calculateAdjacentMines();
    }

  
    private void initializeGrid() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    /** Randomly places exactly {@code numMines} mines across the grid. */
    private void placeMines() {
        Random random = new Random();
        int placed = 0;

        while (placed < numMines) {
            int r = random.nextInt(size);
            int c = random.nextInt(size);

            if (!grid[r][c].isMine()) {
                grid[r][c].setMine(true);
                placed++;
            }
        }
    }

    
    private void calculateAdjacentMines() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!grid[r][c].isMine()) {
                    int count = 0;
                    for (int d = 0; d < 8; d++) {
                        int nr = r + DX[d];
                        int nc = c + DY[d];
                        if (isInBounds(nr, nc) && grid[nr][nc].isMine()) {
                            count++;
                        }
                    }
                    grid[r][c].setAdjacentMines(count);
                }
            }
        }
    }

    
    public void revealCell(int row, int col) {
        if (!isInBounds(row, col)) return;

        Cell target = grid[row][col];

        
        if (target.getState() != CellState.HIDDEN) return;

        target.setState(CellState.REVEALED);

        
        if (target.isMine() || target.getAdjacentMines() > 0) return;

        
        CoordinateQueue queue = new CoordinateQueue();
        queue.enqueue(row, col);

        while (!queue.isEmpty()) {
            int[] coord = queue.dequeue();
            int r = coord[0];
            int c = coord[1];

            
            for (int d = 0; d < 8; d++) {
                int nr = r + DX[d];
                int nc = c + DY[d];

                if (!isInBounds(nr, nc)) continue;

                Cell neighbour = grid[nr][nc];

               
                if (neighbour.getState() != CellState.HIDDEN) continue;
                if (neighbour.isMine()) continue;

                neighbour.setState(CellState.REVEALED);

                
                if (neighbour.getAdjacentMines() == 0) {
                    queue.enqueue(nr, nc);
                }
            }
        }
    }

   
    public GameOutcome getGameState() {
        int revealedSafe = 0;
        int totalSafe = size * size - numMines;

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Cell cell = grid[r][c];
                if (cell.isMine() && cell.getState() == CellState.REVEALED) {
                    return GameOutcome.DEFEAT;
                }
                if (!cell.isMine() && cell.getState() == CellState.REVEALED) {
                    revealedSafe++;
                }
            }
        }

        if (revealedSafe == totalSafe) {
            return GameOutcome.VICTORY;
        }

        return GameOutcome.IN_PROGRESS;
    }

   

    public int getSize() {
        return size;
    }

    public int getNumMines() {
        return numMines;
    }

   
    public Cell getCell(int row, int col) {
        return grid[row][col];
    }

    

    
    private boolean isInBounds(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Cell cell = grid[r][c];
                if (cell.getState() == CellState.HIDDEN) {
                    sb.append('.');
                } else if (cell.isMine()) {
                    sb.append('*');
                } else if (cell.getAdjacentMines() > 0) {
                    sb.append(cell.getAdjacentMines());
                } else {
                    sb.append(' ');
                }
                sb.append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
