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
    public void reorderList(ListNode head) {
        ListNode slow=head;
        ListNode fast=head.next;
        while( fast!=null && fast.next!=null ){
            slow=slow.next;
            fast = fast.next.next;
        }
        Stack<ListNode> stack = new Stack<>();
        ListNode temp = slow.next;
        slow.next=null;
        while(temp!=null){
            stack.push(temp);
            temp=temp.next;
        }
        ListNode curr = head;
        while(!stack.isEmpty()){
            ListNode node = stack.pop();
            node.next = curr.next;
            curr.next=node;
            curr=node.next;
        } 
    }
}
