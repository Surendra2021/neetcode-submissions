class LRUCache {

    class Node{
        Node next,prev;
        int key,val;
        public Node(int key,int val){
            this.val = val;
            this.key = key;
        }
    }
    HashMap<Integer,Node> map = new HashMap<>();
    Node left,right;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        left = new Node(0,0);
        right = new Node(0,0);
        left.next=right;
        right.prev=left;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            remove(map.get(key));
            insert(map.get(key));
            return map.get(key).val;
        }
        return -1;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }
        map.put(key,new Node(key,value));
        insert(map.get(key));
        if(map.size()>capacity){
            Node lru = left.next;
            remove(lru);
            map.remove(lru.key);
        }
    }

    public void insert(Node node){
           Node temp = right.prev;
           node.next = right;
           right.prev = node;
           node.prev = temp;
           temp.next = node;
    }

    public void remove(Node node){

        node.next.prev = node.prev;
        node.prev.next= node.next;
    }
}
