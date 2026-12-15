
class Node {
    int val;
    Node next, prev;
}

public class lab6 {

    static boolean targetSum(Node head, int target) {

        if (head == null)
            return false;

     
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }

        
        Node left = head;
        Node right = tail;

        while (left != right && left.prev != right) {

            int sum = left.val + right.val;

            if (sum == target) {
                return true;
            }

            if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Node head = new Node();
        head.val = 1;

        Node second = new Node();
        second.val = 2;

        Node third = new Node();
        third.val = 4;

        Node fourth = new Node();
        fourth.val = 6;

        Node fifth = new Node();
        fifth.val = 8;

        head.next = second;
        second.prev = head;

        second.next = third;
        third.prev = second;

        third.next = fourth;
        fourth.prev = third;

        fourth.next = fifth;
        fifth.prev = fourth;

        int target = 10;

        System.out.println(targetSum(head, target));
    }
}
