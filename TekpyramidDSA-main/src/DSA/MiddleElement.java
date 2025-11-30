package DSA;

class NodeME {
    int val;
    NodeME next;

    NodeME(int val) {
        this.val = val;
    }
}

public class MiddleElement {

    public static NodeME findMiddle(NodeME head) {
        NodeME slow = head, fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static void main(String[] args) {
        NodeME head = new NodeME(10);
        head.next = new NodeME(20);
        head.next.next = new NodeME(30);
        head.next.next.next = new NodeME(40);

        NodeME mid = findMiddle(head);

        System.out.println("Middle element: " + mid.val);
    }
}
