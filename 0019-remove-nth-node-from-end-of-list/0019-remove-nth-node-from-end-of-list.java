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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size=0;
        
        ListNode temp=head;
        while(temp!=null) {
            size++;
            temp=temp.next;
            
        }

        int index=size-n;
        if(index == 0) return head.next;
        ListNode current= head;
        for(int i=0;i<index-1;i++){
          current=current.next;

        
        }
        current.next=current.next.next;
        return head;
    }
}