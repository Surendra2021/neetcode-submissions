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
        while(fast!=null && fast.next!=null){
               slow=slow.next;
               fast=fast.next.next;
        }
        ListNode list1=head;
        ListNode list2=slow.next;
        slow.next=null;
        ListNode prev=null;
        while(list2!=null){
            ListNode temp = list2.next;
            list2.next = prev;
            prev = list2;
            list2 = temp;

        }
        
        while(list1!=null && prev!=null){
            ListNode temp1 = list1.next;
            ListNode temp2 = prev.next;
            list1.next = prev;
            prev.next = temp1;
            list1=temp1;
            prev=temp2;
        }
        

    }
}
