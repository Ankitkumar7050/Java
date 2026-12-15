
class Node {
    int val;
    Node next, prev;

    Node(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

public class lab4 {


    static Node deleteAfterk(Node head, int k) {

        if (head == null)
            return null;

     
        if (k == 0) {
            Node nextNode = head.next;

            if (nextNode == null)
                return null;

            nextNode.prev = null;
            head.next = null;

            return nextNode;
        }

        Node temp = head;
        int count = 1;


        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }

        if (temp == null || temp.next == null)
            return head;


        Node deleteNode = temp.next;
        Node nextNode = deleteNode.next;

        temp.next = nextNode;

        if (nextNode != null) {
            nextNode.prev = temp;
        }

        deleteNode.next = null;
        deleteNode.prev = null;

        return head;
    }

    static Node insertEnd(Node head, int val) {

        Node newNode = new Node(val);

        if (head == null)
            return newNode;

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }


    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = null;

        head = insertEnd(head, 10);
        head = insertEnd(head, 20);
        head = insertEnd(head, 30);
        head = insertEnd(head, 40);
        head = insertEnd(head, 50);

        System.out.println("Original DLL:");
        printList(head);

        int k = 2;

        head = deleteAfterk(head, k);

        System.out.println("After deletion:");
        printList(head);
    }
}
