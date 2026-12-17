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
    public ListNode deleteDuplicates(ListNode head) {
        
        ListNode last=new ListNode(-1);
        ListNode res=last;
        ListNode curr=head;
        
        while(curr!=null)
        { 
            int count=0;
            ListNode next=curr.next;
            while( next!=null && curr.val==next.val )
            {
                count++;
                next=next.next;
            }
            if(count<1)
            {
                last.next=new ListNode(curr.val);
                last=last.next;
            }
            curr=next;
            
        }

        return res.next;

    }
}