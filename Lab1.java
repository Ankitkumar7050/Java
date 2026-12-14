  class Node {
        int val;
        Node next;
        Node prev;
    }
public class Lab1 {
    static void printForward(Node head){
        Node temp =head;
        while(temp!=null){
            System.out.println(temp.val+" <->");
            temp =temp.next;
        }
        System.out.println("null");
    }
   

    public static void main(String[] args) {
        // Create a doubly linked list that to print it int both directions

        Node head =null, prev=null;
            for(int i=0;i<=5;i++){
         Node newNode =new Node();
        newNode.next =null; newNode.prev =null;
    newNode.val =i * 10;
    if(head ==null )
        head =newNode;
    newNode.prev = prev;
    prev.next= newNode;
    prev =newNode;
}

    }
}

