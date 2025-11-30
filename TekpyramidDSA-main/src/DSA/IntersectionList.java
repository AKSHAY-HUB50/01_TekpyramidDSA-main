package DSA;

class NodeInter {
    int val;
    NodeInter next;

    NodeInter(int val) {
        this.val = val;
    }
}


public class IntersectionList {

    public static NodeInter getIntersectionNode(NodeInter a, NodeInter b) {
        NodeInter p1 = a, p2 = b;

        while (p1 != p2) {
            p1 = (p1 == null) ? b : p1.next;
            p2 = (p2 == null) ? a : p2.next;
        }

        return p1;
    }

    public static void main(String[] args) {
        // Create intersecting lists
        NodeInter common = new NodeInter(30);
        common.next = new NodeInter(40);

        NodeInter a = new NodeInter(10);
        a.next = new NodeInter(20);
        a.next.next = common;

        NodeInter b = new NodeInter(15);
        b.next = common;

        NodeInter intersection = getIntersectionNode(a, b);

        if (intersection != null)
            System.out.println("Intersection at: " + intersection.val);
        else
            System.out.println("No intersection");
    }
}
