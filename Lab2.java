
public class Lab2 {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Insert at Beginning
    static Node insertAtBeginning(Node head, int data) {

        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        newNode.next = head;
        head.prev = newNode;

        head = newNode;

        return head;
    }

    // Insert at End
    static Node insertAtEnd(Node head, int data) {

        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }

    // Print Forward
    static void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        Node head = null;

        head = insertAtBeginning(head, 20);
        head = insertAtBeginning(head, 10);

        head = insertAtEnd(head, 30);
        head = insertAtEnd(head, 40);

        display(head);
    }
}
