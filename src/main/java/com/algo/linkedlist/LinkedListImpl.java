package main.java.com.algo.linkedlist;

public class LinkedListImpl {
    public Node head = null;

    public static void main(String[] args) {
        LinkedListImpl linkedList = new LinkedListImpl();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(2);
        linkedList.add(1);
        linkedList.printNodes();
        linkedList.reverseList();
        System.out.println("After reversing the list...");
        linkedList.printNodes();
        System.out.println("Is palindrome: "+linkedList.isPalindrome());
    }

    private Node reverseList(Node head) {
        Node prev = null;
        Node next;
        while (head != null) {
            next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    private void reverseList() {
        Node prev = null;
        Node next;
        while (head != null) {
            next = head.next;
            head.next = prev;
            prev = head;
            head = next;
   /*         System.out.print(" Head...");
            printNodes(head);
            System.out.print(" Prev...");
            printNodes(prev);
            System.out.print(" Next...");
            printNodes(next);
            System.out.println("____________________");*/
        }
        head = prev;
    }

    private boolean isPalindrome() {
        if (head == null || head.next == null)
            return false;
        Node fast = head;
        Node slow = head;
        Node secondHead = null;
        while (true) {
            fast = fast.next.next;
            if (fast.next == null) {
                secondHead = slow.next.next;
                break;
            }
            if (fast == null) {
                secondHead = slow.next;
                break;
            }
            slow = slow.next;
        }
        secondHead = reverseList(secondHead);
        while (secondHead != null) {
            if (secondHead.value != head.value)
                return false;
            secondHead = secondHead.next;
            head = head.next;
        }
        return true;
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

    public void printNodes(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "    ");
            temp = temp.next;
        }
        System.out.println();
    }
}


