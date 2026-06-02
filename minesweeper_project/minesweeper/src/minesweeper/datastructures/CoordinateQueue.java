package minesweeper.datastructures;


public class CoordinateQueue {

    
    private static class CoordinateNode {
        final int row;
        final int col;
        CoordinateNode next;

        CoordinateNode(int row, int col) {
            this.row = row;
            this.col = col;
            this.next = null;
        }
    }

  

    private CoordinateNode head; 
    private CoordinateNode tail; 
    private int size;

    
    public CoordinateQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    
    public void enqueue(int row, int col) {
        CoordinateNode newNode = new CoordinateNode(row, col);
        if (tail != null) {
            tail.next = newNode;
        }
        tail = newNode;
        if (head == null) {
            head = newNode;
        }
        size++;
    }

   
    public int[] dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot dequeue from an empty CoordinateQueue.");
        }
        int[] coordinate = {head.row, head.col};
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return coordinate;
    }

    
    public boolean isEmpty() {
        return size == 0;
    }

   
    public int size() {
        return size;
    }
}
