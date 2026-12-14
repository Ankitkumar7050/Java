
class Node {
    int val;
    Node next;
    Node prev;
}

public class Lab1 {

    // Print from head to tail
    static void printForward(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Print from tail to head
    static void printBackward(Node head) {

        Node temp = head;

        // First find the tail
        while (temp.next != null) {
            temp = temp.next;
        }

        // Now print backward
        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.prev;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = null;
        Node prev = null;

        // Create nodes
        for (int i = 0; i <= 5; i++) {

            Node newNode = new Node();

            newNode.val = i * 10;
            newNode.next = null;
            newNode.prev = null;

            if (head == null) {
                head = newNode;
            } else {
                prev.next = newNode;
                newNode.prev = prev;
            }

            prev = newNode;
        }

        System.out.println("Forward:");
        printForward(head);

        System.out.println("Backward:");
        printBackward(head);
    }
}
