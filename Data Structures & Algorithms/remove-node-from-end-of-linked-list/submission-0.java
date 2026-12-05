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
        int size =0;
        ListNode temp = head;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
        //head
        if(size-n==0){
            head= head.next;
            return head;
        }
        ///5-3 n=1 when head at 4 5-4 =1 ans
        ListNode curr = head;
        for(int i=1;i<=size-n;i++){
            temp = curr;
            curr= curr.next;
        }
        System.out.println(curr.val);
        temp.next = curr.next;

    
        
        return head;
    }
}
