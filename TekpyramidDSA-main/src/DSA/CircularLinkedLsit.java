package DSA;

class Node2 {
    int value;
    Node2 next;
}

public class CircularLinkedLsit {

    public Node2 head, tail;
    public int size;

    // Create Circular Singly Linked List
    public void creationOfCSL(int value) {
        Node2 node = new Node2();
        node.value = value;
        node.next = node; // Points to itself

        head = tail = node;
        size = 1;
    }

    // Insertion in Circular Linked List
    public void insertion(int location, int value) {
        Node2 node = new Node2();
        node.value = value;

        if (head == null) {
            creationOfCSL(value);
            return;
        }

        if (location == 0) {
            // Insert at beginning
            node.next = head;
            head = node;
            tail.next = head;
        }
        else if (location >= size) {
            // Insert at end
            tail.next = node;
            tail = node;
            tail.next = head;
        }
        else {
            // Insert at specific location
            Node2 temp = head;
            int index = 0;

            while (index < location - 1) {
                temp = temp.next;
                index++;
            }

            node.next = temp.next;
            temp.next = node;
        }

        size++;
    }

    // Traverse Circular Linked List
    public void forwardTraverse() {
        System.out.println("*************** Forward Traverse ***************");

        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        Node2 temp = head;

        for (int i = 0; i < size; i++) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        CircularLinkedLsit cs = new CircularLinkedLsit();

        cs.creationOfCSL(20);
        cs.insertion(0, 30);
        cs.insertion(1, 40);
        cs.insertion(2, 50);
        cs.insertion(3, 60);
        cs.insertion(4, 70);

        cs.forwardTraverse();
    }
}
