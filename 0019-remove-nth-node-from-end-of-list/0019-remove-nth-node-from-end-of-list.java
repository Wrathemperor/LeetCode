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
        ListNode f=head;
        ListNode l=head;
        while(n-->0){
            l=l.next;
        }
        if(l==null)return head.next;

        while(l.next!=null){
            f=f.next;
            l=l.next;
        }
        f.next=f.next.next;
        return head;

    }
}