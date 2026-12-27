package Exercise1;

public class SinglyLinkedList {
    private Node head;

    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void display() {
        Node current = head;

        if (current == null) {
            System.out.println("NULL");
            return;
        }

        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    /*
     * Two-pass approach:
     * 1) Count the nodes, then 2) move to index count / 2.
     * This selects the second middle node when the list length is even.
     * Time: O(n) (two linear traversals); extra space: O(1).
     * A fast/slow-pointer approach is also possible, but counting makes
     * the required count / 2 index rule explicit.
     */
    public Node findMiddle() {
        if (head == null) {
            return null;
        }

        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        int middleIndex = count / 2;
        current = head;
        for (int i = 0; i < middleIndex; i++) {
            current = current.next;
        }

        return current;
    }

    public Node getHead() {
        return head;
    }
}
