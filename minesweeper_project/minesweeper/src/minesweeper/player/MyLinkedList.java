package minesweeper.player;


public class MyLinkedList {

    private NodeMove head; 
    private NodeMove tail; 
    private int size;

    
    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

   
    public void insert(Move move) {
        if (move == null) {
            throw new IllegalArgumentException("Cannot insert a null Move.");
        }
        NodeMove newNode = new NodeMove(move);

        if (tail != null) {
            tail.next = newNode;
        }
        tail = newNode;

        if (head == null) {
            head = newNode;
        }
        size++;
    }

   
    public NodeMove getHead() {
        return head;
    }

    
    public int size() {
        return size;
    }

    
    public boolean isEmpty() {
        return size == 0;
    }

    
    public String toString() {
        StringBuilder sb = new StringBuilder("MyLinkedList[");
        NodeMove current = head;
        while (current != null) {
            sb.append(current.getMove());
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
