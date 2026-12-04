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
        Node temp;
        temp = head;
        HashMap<Node,Node> map = new HashMap<>();
        while(temp!=null){
            map.put(temp,new Node(temp.val));
            temp = temp.next;
        }

        temp = head;
        Node curr;
        while(temp!=null){
            curr= map.get(temp);
            curr.next = map.get(temp.next);
            curr.random = map.get(temp.random);
            curr= curr.next;
            temp=temp.next;

        }
        return map.get(head);
        
    }
}
