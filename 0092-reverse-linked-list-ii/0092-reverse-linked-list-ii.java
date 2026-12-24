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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right) return head;

        ListNode dummy=new ListNode(0);
        dummy.next=head;

        ListNode leftNode=dummy;
        for(int i=1;i<left;i++){
            leftNode=leftNode.next;
        }
        ListNode prev=null;
        ListNode curr=leftNode.next;
        for(int i=0;i<=right-left;i++){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode leftleaf=leftNode.next;
        leftNode.next=prev;
        leftleaf.next=curr;
        return dummy.next;



    }
}