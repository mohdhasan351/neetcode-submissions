/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b)->(a.val-b.val));
        //all the heads are in the minHeap and we will get the smallest head val
        for(int i=0;i<lists.length;i++){
            ListNode head = lists[i];
            if(head!=null)
            minHeap.offer(head);
        }
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while(minHeap.size()>0){
            temp.next = minHeap.peek();
            temp = temp.next;
            ListNode next = minHeap.poll().next;
            //if we found null in next pointer
            if(next!=null)
            minHeap.offer(next);
        }

        return dummy.next;
        
    }
}
