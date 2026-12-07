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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode newHead = new ListNode();
        ListNode temp = newHead;
        ListNode l1Iter =  list1;
        ListNode l2Iter =  list2;
        while(l1Iter != null && l2Iter != null ){
            if(l1Iter.val <= l2Iter.val){
                newHead.next = l1Iter;
                l1Iter = l1Iter.next;
            }else {
                newHead.next = l2Iter;
                l2Iter =  l2Iter.next;
            }
            newHead = newHead.next;
        }

        while(l1Iter != null){
            newHead.next = l1Iter;
            l1Iter = l1Iter.next;
            newHead = newHead.next;
        }

        while(l2Iter != null){
            newHead.next = l2Iter;
            l2Iter = l2Iter.next;
            newHead = newHead.next;
        }

        return temp.next;
    }
}