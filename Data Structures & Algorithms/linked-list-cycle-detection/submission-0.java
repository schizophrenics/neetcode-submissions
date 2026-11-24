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
        // two runners
        // one moves one by one 
        // other moves two by one

        if(head == null){
            return false;
        }
        ListNode first = head;
        ListNode second = head.next;

        while(first != second){
            if(second == null || second.next == null){
                break;
            }
            first = first.next;
            second = second.next.next;
        }

        if(first == second){
            return true;
        }
        return false;
    }
}
