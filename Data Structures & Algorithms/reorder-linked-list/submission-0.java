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
    if (head == null || head.next == null) return;

    // 1) Find the middle (slow ends at the end of the first half)
    ListNode slow = head, fast = head;
    while (fast.next != null && fast.next.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 2) Cut the list in two and reverse the second half
    ListNode second = slow.next;
    slow.next = null;                 // first half now ends here
    ListNode prev = null;
    while (second != null) {          // same as Reverse Linked List
        ListNode next = second.next;
        second.next = prev;
        prev = second;
        second = next;
    }
    second = prev;                    // head of the reversed second half

    // 3) Merge the two halves one by one
    ListNode first = head;
    while (second != null) {
        ListNode next1 = first.next;  // save the way forward in both lists
        ListNode next2 = second.next;
        first.next = second;          // first → second
        second.next = next1;          // second → next of first
        first = next1;
        second = next2;
    }
}
}
