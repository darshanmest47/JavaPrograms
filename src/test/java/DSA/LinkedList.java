package DSA;

class LinkedNode {
    int data;
    LinkedNode next;

    public LinkedNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList {
    public static void main(String[] args) {
        LinkedNode node1 = new LinkedNode(1);
        LinkedNode node2 = new LinkedNode(2);
        LinkedNode node3 = new LinkedNode(3);
        LinkedNode node4 = new LinkedNode(4);

        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        displayNodes(node1);
        System.out.println();
        reverseList(node1);
    }

    public static void displayNodes(LinkedNode head) {
        if (head == null) System.out.println("null");
        else {
            LinkedNode temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ---->");
                temp = temp.next;
            }
            System.out.print("null");
        }

    }

    public static void reverseList(LinkedNode head) {
        if (head == null) System.out.println("null");
        else {
            LinkedNode current = head;
            LinkedNode prev = null;
            LinkedNode next = null;

            while (current != null) {
                next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            displayNodes(prev);
        }
    }
}
