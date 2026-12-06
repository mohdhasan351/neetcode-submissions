/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        //For linking random we need hashmap
        HashMap<Node,Node> map = new HashMap<>();
        Node dummy = new Node(0);
        Node temp = dummy;
        Node tempHead = head;
        while(head!=null){
            //new node in memory is created not reference
            Node curr = new Node(head.val);
            //storing original node as key and new (for linking random in second pass)
            map.put(head,curr);
            //reference of curr is linked to dummy
            dummy.next = curr;
            dummy= dummy.next;
            head = head.next;
        }

        head=tempHead;
        while(head!=null){
            // key = head // map.get(head) means now it is new node so we do .random
            // = map.get(key.random) means head is key and .random will give us node (head)key
            //is pointing if it is some node then it give use value ( which is newly created node)
            //if it is null then we will get null and null will be assigned to random newly created 
            //it will only be null when original linkedlist is linked to null using random
            map.get(head).random = map.get(head.random);
            head = head.next;
        }

        dummy = temp.next;
        return dummy;

    }
}
