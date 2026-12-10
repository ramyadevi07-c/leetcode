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
    public ListNode reverseKGroup(ListNode head, int k) {
        // Nothing to flip if list is empty or group size is 1
        if (head == null || k <= 1) {
            return head;
        }

        // Fake node before 'head' so we never lose the start of the list
        ListNode anchor = new ListNode(0, head);

        // Node right BEFORE the group we are about to flip
        ListNode beforeGroup = anchor;

        while (true) {
            // Find the k-th node (the end of this group). Returns null if fewer than k nodes remain.
            ListNode groupEnd = findKthNode(beforeGroup, k);
            if (groupEnd == null) {
                break; // Not enough nodes left -> leave them untouched
            }

            // Node right AFTER this group (saved so we don't lose the rest of the list)
            ListNode afterGroup = groupEnd.next;

            // First node of this group before flipping (will become the LAST node after flipping)
            ListNode firstInGroup = beforeGroup.next;

            // Start 'prev' at 'afterGroup' so the flipped group links straight to what comes next
            ListNode prev = afterGroup;
            ListNode curr = firstInGroup;

            // Flip arrows inside this group until we hit 'afterGroup'
            while (curr != afterGroup) {
                ListNode nextNode = curr.next; // Save next node before changing 'curr.next'
                curr.next = prev;            // Point 'curr' backward to 'prev'
                prev = curr;                 // Move 'prev' one step forward
                curr = nextNode;             // Move 'curr' one step forward
            }

            // Attach 'beforeGroup' to 'groupEnd' (which is now the front of this flipped group)
            beforeGroup.next = groupEnd;

            // Move 'beforeGroup' to 'firstInGroup' (now the end of this group) for the next round
            beforeGroup = firstInGroup;
        }

        // 'anchor.next' points to the real head of the final list
        return anchor.next;
    }

    // Walks 'k' steps forward from 'start' and returns that node, or null if fewer than 'k' exist
    private ListNode findKthNode(ListNode start, int k) {
        ListNode walker = start;
        for (int step = 0; step < k; step++) {
            if (walker.next == null) {
                return null;
            }
            walker = walker.next;
        }
        return walker;
    }
}