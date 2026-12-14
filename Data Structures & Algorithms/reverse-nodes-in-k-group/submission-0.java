class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode curr = head;
        int totalNode = 0;
        while (curr != null) {
            totalNode++;
            curr = curr.next;
        }

        ListNode newHead = head; // Defaults to original head if totalNode < k
        ListNode prevlocaltail = null;
        ListNode localtail = head;

        while (totalNode >= k) {
            ListNode[] reversed = reverseNode(localtail, k);
            ListNode localhead = reversed[0]; // prev (new head of this group)
            ListNode nextGroup = reversed[1]; // curr (start of next group)

            if (prevlocaltail == null) {
                // First group: capture its reversed head as the final answer
                newHead = localhead;
            } else {
                // Subsequent groups: connect previous group's tail to this group's head
                prevlocaltail.next = localhead;
            }

            // Connect this group's tail to the start of the next group
            localtail.next = nextGroup;

            // Advance pointers for the next iteration
            prevlocaltail = localtail;
            localtail = nextGroup;

            totalNode = totalNode - k;
        }

        return newHead;
    }

    public ListNode[] reverseNode(ListNode curr, int k) {
        ListNode prev = null;
        for (int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return new ListNode[]{prev, curr};
    }
}
