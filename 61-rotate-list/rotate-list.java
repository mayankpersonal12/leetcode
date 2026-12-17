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
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0 || head==null || head.next==null)return head;


        int size=0;
        ListNode temp=head;
        while(temp!=null)
        {
            size++;
            temp=temp.next;
        }

        k=k%size;

        if(k==0)return head;

            temp=head;
        for(int i=0;i<size-k-1;i++)
        {
            temp=temp.next;
        }

        ListNode last=temp.next;
        ListNode start=last;

        while(last.next!=null)
        {
            last=last.next;
        }

        last.next=head;
        temp.next=null;

        return start;
    }
}