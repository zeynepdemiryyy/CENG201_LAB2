package Exercise1;

public class MiddleNodeDemo {
    public static void main(String[] args) {
        System.out.println("=== Find Middle Node Demo ===");

        SinglyLinkedList list1 = new SinglyLinkedList();
        int[] values1 = {1, 2, 3, 4, 5};
        for (int value : values1) {
            list1.add(value);
        }

        System.out.print("Test 1 List: ");
        list1.display();
        Node middle1 = list1.findMiddle();
        System.out.println("Middle node: " + (middle1 == null ? "null" : middle1.data));

        SinglyLinkedList list2 = new SinglyLinkedList();
        int[] values2 = {10, 20, 30, 40, 50, 60};
        for (int value : values2) {
            list2.add(value);
        }

        System.out.print("Test 2 List: ");
        list2.display();
        Node middle2 = list2.findMiddle();
        System.out.println("Middle node: " + (middle2 == null ? "null" : middle2.data));
    }
}
