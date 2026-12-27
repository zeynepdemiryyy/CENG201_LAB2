package Exercise2;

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
     * 1) Count the nodes, then 2) locate index count / 2.
     * This removes the second middle node for an even-sized list.
     * Time: O(n) (two linear traversals); extra space: O(1).
     * A fast/slow-pointer approach is an alternative, but counting
     * directly expresses the required count / 2 index rule.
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

    /*
     * Two-pass approach: count the nodes, then unlink the node at
     * index count / 2. Time: O(n); extra space: O(1).
     * Counting first makes the even-length (second-middle) rule explicit.
     */
    public void deleteMiddle() {
        if (head == null) {
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        int middleIndex = count / 2;
        Node previous = null;
        current = head;

        for (int i = 0; i < middleIndex; i++) {
            previous = current;
            current = current.next;
        }

        // Skip the target node so it is no longer part of the list.
        previous.next = current.next;
    }

    public Node getHead() {
        return head;
    }
}
