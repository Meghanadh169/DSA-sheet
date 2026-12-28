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
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;

        ListNode l=list1;
        ListNode r=list2;
        while(l!=null && r!=null){

            if(l.val<r.val){
                curr.next=l;
                l=l.next;
            }
            else{
                curr.next=r;
                r=r.next;
            }
            curr=curr.next;
        }
       if (l != null) {
    curr.next = l;
} else {
    curr.next = r;
}
        return dummy.next;
    }
}