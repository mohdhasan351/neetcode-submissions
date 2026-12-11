class LRUCache {
    private final HashMap<Integer,Node> map;
    private final int capacity;
    private final Node head;
    private final Node tail;
    private class Node{
        int val;
        int key;
        Node next,prev;
        Node(int key,int value){
            this.key = key;
            this.prev = null;
            this.next = null;
            this.val = value;
        }
    }
    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.capacity = capacity;
        this.head = new Node(-1,-1);
        this.tail = new Node(-1,-1);
        //linking so that everyting will insert and delete form between the nodes
        head.next = tail;
        tail.prev = head;

    }
    
    public int get(int key) {
        if(map.get(key)==null) return -1;
        //get means accessed means put it forward in head most recent used
        Node node = map.get(key);

        //disconnecting that node so that it will not repeat
        node.next.prev = node.prev;
        node.prev.next = node.next;
        addingToHead(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        

        //update the value
        if(get(key)!=-1){
            Node node = map.get(key);
            node.val = value;
            return;
        }

        //capacity check and eviction
        if(capacity<=map.size()){
            Node lastNode = tail.prev;
            lastNode.prev.next = tail;
            tail.prev = lastNode.prev;

            //remove from map
            map.remove(lastNode.key);
        }

        Node node = new Node(key,value);
        addingToHead(node);

        //adding to hashmap
        map.put(key,node);
        

    }

        //most recently used/inserted node
    public void addingToHead(Node node){
         //tail when no other node
        //or next node prev bcoz head is dumy
        head.next.prev = node;
        node.next = head.next;
        //linking head;
        head.next = node;
        node.prev= head;

    }
}
