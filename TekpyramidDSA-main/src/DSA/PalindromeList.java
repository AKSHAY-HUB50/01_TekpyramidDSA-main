package DSA;

class NodePalindrome {
    int val;
    NodePalindrome next;

    NodePalindrome(int val) {
        this.val = val;
    }
}

public class PalindromeList {

    public static boolean isPalindrome(NodePalindrome head) {
        if (head == null || head.next == null) return true;

        // Step 1: Find middle
        NodePalindrome slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half
        NodePalindrome second = reverse(slow.next);

        // Step 3: Compare both halves
        NodePalindrome first = head;
        while (second != null) {
            if (first.val != second.val) return false;
            first = first.next;
            second = second.next;
        }

        return true;
    }

    private static NodePalindrome reverse(NodePalindrome head) {
        NodePalindrome prev = null, curr = head;
        while (curr != null) {
            NodePalindrome next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        // 1 -> 2 -> 3 -> 2 -> 1
        NodePalindrome head = new NodePalindrome(1);
        head.next = new NodePalindrome(2);
        head.next.next = new NodePalindrome(3);
        head.next.next.next = new NodePalindrome(2);
        head.next.next.next.next = new NodePalindrome(1);

        System.out.println("Is Palindrome? " + isPalindrome(head));
    }
}

