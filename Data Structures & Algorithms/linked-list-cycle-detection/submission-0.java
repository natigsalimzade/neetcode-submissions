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
    public boolean hasCycle(ListNode head) {
        ListNode curr = head;
        Set<ListNode> set = new HashSet<>();
        boolean hasCycle = false;

        while (curr != null) {
            if (!set.add(curr)) {
                hasCycle = true;
                break;
            } else {
                ListNode next = curr.next;
                curr = next;
            }
        }

        return hasCycle;
    }
}
