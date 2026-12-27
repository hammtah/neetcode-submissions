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
        HashSet<ListNode> seen = new HashSet<>();
        ListNode tmp = head;
        while(tmp != null && seen.contains(tmp) == false) {
            seen.add(tmp);
            tmp = tmp.next;
        }
        return seen.contains(tmp);
        
    }
}
