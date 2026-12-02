package sll;

/**
 * Node for a singly linked list (SLL).
 */
public class Node {

    public long data;
    public Node next;

    public Node(long data) {
        this.data = data;
        next = null;
    }

    public static String canonical(Node node) {
        if (node == null) {
            return "[]";
        }
        return "[" + node.data + "]";
    }

    @Override
    public String toString() {
        return "[Node data=" + data + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Node other = (Node) obj;
        return this.data == other.data;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(data);
    }
}
