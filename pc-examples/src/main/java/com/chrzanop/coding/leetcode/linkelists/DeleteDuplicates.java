package com.chrzanop.coding.leetcode.linkelists;

public class DeleteDuplicates {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;

        while(current !=null && current.next != null) {
            ListNode next = current.next;
            if(current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }


    class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
