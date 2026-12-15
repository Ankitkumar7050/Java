
class Node {
    int val;
    Node next, prev;
}

public class Lab3 {

    static Node insertAfterK(Node head, int k) {

        if (head == null)
            return head;

        Node temp = head;
        int count = 1;

        // Reach kth node
        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }

        if (temp == null)
            return head;

        // Create new node
        Node curr = new Node();
        curr.val = 999;

        // Store next node
        Node nextNode = temp.next;

        // Connect new node
        curr.prev = temp;
        curr.next = nextNode;

        temp.next = curr;

        if (nextNode != null) {
            nextNode.prev = curr;
        }

        return head;
    }

    // Print DLL
    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node();
        head.val = 10;

        Node second = new Node();
        second.val = 20;

        Node third = new Node();
        third.val = 30;

        head.next = second;
        second.prev = head;

        second.next = third;
        third.prev = second;

        System.out.println("Before insertion:");
        printList(head);

        head = insertAfterK(head, 2);

        System.out.println("After insertion:");
        printList(head);
    }
}
