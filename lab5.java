
class Node {
    int val;
    Node next, prev;
}

public class lab5 {

    static boolean checkpal(Node head) {

        if (head == null)
            return true;

        Node tail = head;

     
        while (tail.next != null) {
            tail = tail.next;
        }

        Node left = head;
        Node right = tail;

        while (left != right && left.prev != right) {

            if (left.val != right.val) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return true;
    }

    public static void main(String[] args) {

        Node head = new Node();
        head.val = 1;

        Node second = new Node();
        second.val = 2;

        Node third = new Node();
        third.val = 3;

        Node fourth = new Node();
        fourth.val = 2;

        Node fifth = new Node();
        fifth.val = 1;

        head.next = second;
        second.prev = head;

        second.next = third;
        third.prev = second;

        third.next = fourth;
        fourth.prev = third;

        fourth.next = fifth;
        fifth.prev = fourth;

        System.out.println(checkpal(head));
    }
}
