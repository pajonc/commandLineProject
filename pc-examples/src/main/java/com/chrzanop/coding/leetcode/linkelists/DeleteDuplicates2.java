package com.chrzanop.coding.leetcode.linkelists;

public class DeleteDuplicates2 {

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
