class LRUCache {
    
    class Node {
        Node next,prev;
        int key,value;
        public Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }
    int size=0;
    private Node head,tail;
    HashMap<Integer,Node> map = new HashMap<>();
    public LRUCache(int capacity) {
       
       this.size = capacity;
       head = new Node(0,0);
       tail = new Node(0,0);
       head.next = tail;
       tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        } 

        Node node = map.get(key);
        remove(node);
        insertNode(node.key,node.value);
        return node.value;

    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }
        if(map.size()==size) {
            remove(tail.prev);
        }
        insertNode(key,value);
    }

    public void insertNode(int key,int value){
        Node node = new Node(key,value);
        map.put(key,node);
        node.next = head.next;
        node.next.prev = node;
        node.prev = head;
        head.next = node;
    }
    public void remove(Node node){
        map.remove(node.key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}
