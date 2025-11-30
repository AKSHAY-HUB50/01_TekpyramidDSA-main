package DSA;


class Node {
    Object data;
    Node next;

    public Node(Object data) {
        this.data = data;
    }
}

class StackImp {
    Node head;
    int count = 0;

    // Push at head (O(1))
    public void push(Object data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        count++;
    }

    public int size() {
        return count;
    }

    public void display() {
        Node curr = head;
        if (curr == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements:");
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    public Object peek() {
        if (isEmpty()) return null;
        return head.data;
    }

    public Object pop() {
        if (isEmpty()) return null;
        Object temp = head.data;
        head = head.next;
        count--;
        return temp;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
