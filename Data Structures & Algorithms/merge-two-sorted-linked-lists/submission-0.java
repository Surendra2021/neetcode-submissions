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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp;
        ListNode head;
        if(list1==null){
            return list2;
        } 
        if(list2==null){
            return list1;
        } 
        
        if(list1.val>list2.val){
            head = list2;
            list2=list2.next;
            temp = head;
        } else {
            head = list1;
            list1=list1.next;
            temp = head;
            
        }
        while(list1!=null && list2!=null){
            if(list1.val>list2.val){
                temp.next = list2;
                temp = temp.next;
                list2 = list2.next;

            }else{
                temp.next = list1;
                temp = temp.next;
                list1 = list1.next;
            }
        }
        if(list1!=null){
            temp.next = list1;
        }
        if(list2!=null){
            temp.next = list2;
        }

        return head;
    }
}