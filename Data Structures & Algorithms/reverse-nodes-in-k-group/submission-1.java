class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        int count = 0;
        for (ListNode curr = head; curr != null; curr = curr.next) count++;

        ListNode newHead = head, prevTail = null, curr = head;

        while (count >= k) {
            ListNode tail = curr, prev = null;
            for (int i = 0; i < k; i++) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            if (prevTail == null) newHead = prev;
            else prevTail.next = prev;

            tail.next = curr;
            prevTail = tail;
            count -= k;
        }

        return newHead;
    }
}
