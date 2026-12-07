package com.chrzanop.coding.leetcode.linkelists;

public class DeleteDuplicates2 {

    //O(n) time and O(1) extra space
    public ListNode deleteDuplicates(ListNode head) {

        if(head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1, head);

        ListNode pointerA = head;
        ListNode pointerB = head.next;

        int value = head.val;

        ListNode prev = dummy;

        while(pointerA != null && pointerB != null) {
            if(pointerA.val != pointerB.val) {
                pointerA = pointerA.next;
                pointerB = pointerB.next;
                prev = prev.next;
            } else {
                while(pointerA !=null && pointerB !=null && pointerA.val == pointerB.val) {
                    pointerA = pointerA.next;
                    pointerB = pointerB.next;
                }
                prev.next = pointerB;
                if(pointerB == null) break;
                pointerA = pointerA.next;
                pointerB = pointerB.next;
            }
        }
        return dummy.next;
    }

    //O(n) time and O(1) extra space
    public ListNode deleteDuplicatesAI(ListNode head) {
        ListNode dummy = new ListNode(-1, head);
        ListNode prev = dummy;
        ListNode cur = head;

        while (cur != null) {
            if (cur.next != null && cur.val == cur.next.val) {
                while (cur.next != null && cur.val == cur.next.val) {
                    cur = cur.next;
                }
                prev.next = cur.next;   // skip the whole run of duplicates
            } else {
                prev = prev.next;
            }
            cur = cur.next;
        }
        return dummy.next;
    }


    class ListNode {
        int val;
        DeleteDuplicates2.ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, DeleteDuplicates2.ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
