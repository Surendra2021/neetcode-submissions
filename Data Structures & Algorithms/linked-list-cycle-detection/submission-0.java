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
    public boolean hasCycle(ListNode head) {
        ListNode start=head;
        ListNode end=head.next;
        if(start==null || end==null){
            return false;
        }
        while(start!=end){
            if(end==null || end.next ==null){
                return false;
            }
            start= start.next;
            end = end.next.next;

        }
        return true;
    }
}
