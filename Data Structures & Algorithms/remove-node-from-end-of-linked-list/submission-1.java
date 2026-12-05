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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size=0;
        ListNode curr = head;
        while(curr!=null){
            curr = curr.next;
            size++;
        }

        ListNode dummy = new ListNode(0,head);
        ListNode prev = dummy;
        //right before the target node
        for(int i=0;i<size-n;i++){
            prev= prev.next;
        }

        //skip the target node and link current node to the next node;
        //prev is right before the target prev.next is pointing to target so changing it to 
        //point to the next of the target
        //it will work even when head is the target bcoz we are using dummy with 0 val and pointing to the head as dummy.next so when size =2 and n=2 means head and loop will not execute then this prev.next means head and we are doing prev.next.next which is head.next
        prev.next = prev.next.next;

        //head is isolated now cut off in case of head as target 
        return dummy.next;
    }
}
