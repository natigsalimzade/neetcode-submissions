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
        int size = 0;
        ListNode prev = head;

        while(prev != null){
            prev = prev.next;
            size++;
        }

        if(size == n){
            return head.next;
        } else {

            prev = head;
            int target = 0;
            while (prev.next != null) {
                if (size - target - 1 == n) {
                    prev.next = prev.next.next;
                    break;
                }
                prev = prev.next;
                target++;
            }
        }

        return head;
    }
}
