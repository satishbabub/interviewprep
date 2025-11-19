package main.java.com.algo.linkedlist;

public class LinkedListMiddleNode {
    public Node head = null;

    public static void main(String[] args) {
        LinkedListMiddleNode linkedList = new LinkedListMiddleNode();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);
        linkedList.add(6);
       // linkedList.add(7);
        linkedList.printNodes();
        System.out.println("Middle Node: "+linkedList.getMiddleNode().value);
    }

    public Node getMiddleNode() {
        Node slow = head;
        Node fast = head;
        while(true){
            fast = fast.next.next;
            slow = slow.next;
            if(fast.next == null || fast.next.next == null){
                return slow.next;
            }
        }

        //return slow.next;
    }

    public void add(int value) {
        if (head == null) {
            head = new Node(null, value);
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = new Node(null, value);
        }
    }

    public void printNodes() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "    ");
            temp = temp.next;
        }
        System.out.println();
    }
}
