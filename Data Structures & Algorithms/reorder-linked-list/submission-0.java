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

        if(head == null || head.next == null) {
            return;
        }

        ListNode slow = head, fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        ListNode temp = slow.next;
        slow.next = null;
        ListNode rev = reverseList(temp);
        ListNode fro = head;

        ListNode _temp = new ListNode();

        while(fro != null && rev != null) {
            _temp.next = fro;
            fro = fro.next;
            _temp.next.next = rev;
            _temp = rev;
            rev = rev.next;
        }
        if(fro != null) {
            _temp.next = fro;
        }
        if(rev != null) {
            _temp.next = rev;
        }

        head = _temp.next;

        // middle = slow
    }

    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) {
            return head;
        }

        ListNode curr = head;
        ListNode prev = null;

        while(curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        } 

        return prev;
    }
}
