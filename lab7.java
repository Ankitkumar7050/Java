
class Node {
    int val;
    Node next, prev;
}

public class lab7 {

    static Node reverse(Node head) {

        Node curr = head;
        Node prevNode = null;

        while (curr != null) {

       
            Node nextNode = curr.next;

       
            curr.next = prevNode;
            curr.prev = nextNode;

         
            prevNode = curr;
            curr = nextNode;
        }

      
        return prevNode;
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

        head = reverse(head);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}
