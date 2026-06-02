package minesweeper.player;


public class NodeMove {

    private final Move move;
    NodeMove next; 
    public NodeMove(Move move) {
        this.move = move;
        this.next = null;
    }

    public Move getMove() {
        return move;
    }

    public NodeMove getNext() {
        return next;
    }

    
    public String toString() {
        return "NodeMove{move=" + move + "}";
    }
}
