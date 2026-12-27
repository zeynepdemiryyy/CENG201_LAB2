package Exercise2;

public class DeleteMiddleDemo {
    public static void main(String[] args) {
        System.out.println("=== Delete Middle Node Demo ===");

        SinglyLinkedList list1 = new SinglyLinkedList();
        int[] values1 = {1, 2, 3, 4, 5};
        for (int value : values1) {
            list1.add(value);
        }

        System.out.print("Test 1 Before: ");
        list1.display();
        list1.deleteMiddle();
        System.out.print("Test 1 After:  ");
        list1.display();

        SinglyLinkedList list2 = new SinglyLinkedList();
        int[] values2 = {10, 20, 30, 40, 50, 60};
        for (int value : values2) {
            list2.add(value);
        }

        System.out.print("Test 2 Before: ");
        list2.display();
        list2.deleteMiddle();
        System.out.print("Test 2 After:  ");
        list2.display();

        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.add(999);

        System.out.print("Test 3 Before: ");
        list3.display();
        list3.deleteMiddle();
        System.out.print("Test 3 After:  ");
        list3.display();
    }
}
