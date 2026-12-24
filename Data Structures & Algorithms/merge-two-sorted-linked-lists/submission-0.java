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
        ListNode merge = null;
        ListNode tail = null;
        ListNode listCurr = list1;
        ListNode listCurr2 = list2;
        while(listCurr != null && listCurr2 != null) {
         if(listCurr.val <= listCurr2.val) {
            ListNode node = new ListNode(listCurr.val);
            if(merge == null) {
                merge = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            listCurr = listCurr.next;
         } else {
            ListNode node = new ListNode(listCurr2.val);
            if(merge == null) {
                merge = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            listCurr2 = listCurr2.next;
         }
        }
        while(listCurr != null) {
            ListNode node = new ListNode(listCurr.val);
            if(merge == null) {
                merge = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            listCurr = listCurr.next;
        }
        while(listCurr2 != null) {
            ListNode node = new ListNode(listCurr2.val);
            if(merge == null) {
                merge = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            listCurr2 = listCurr2.next;
        }
        return merge;
    }
}