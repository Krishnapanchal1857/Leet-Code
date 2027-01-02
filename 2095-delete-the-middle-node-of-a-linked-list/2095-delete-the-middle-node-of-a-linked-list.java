class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null)
            return null;

        int n = 0;
        ListNode temp = head;

        // Count the total number of nodes
        while (temp != null) {
            n++;
            temp = temp.next;
        }

        // Calculate the middle index
        int mid = n / 2;
        temp = head;

        // Locate the node before the middle
        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        // Delete the middle node
        temp.next = temp.next.next;

        return head;
    }
}