class LRUCache {
    
    class Node{
        Node prev,next;
        int val,key;
        public Node(int key,int val){
            this.key =key;
            this.val = val;
        }
    }
    HashMap<Integer,Node> map = new HashMap<>();
    Node left,right;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        left = new Node(0,0);
        right = new Node(0,0);
        left.next = right;
        right.prev = left;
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

    public void insert(Node root){
        Node temp = right.prev;
        right.prev = root;
        root.next = right;
        root.prev = temp;
        temp.next = root;
    }

    public void remove(Node root){
        root.next.prev = root.prev;
        root.prev.next = root.next;
    }
}
