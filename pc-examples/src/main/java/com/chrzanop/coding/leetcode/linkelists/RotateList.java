package com.chrzanop.coding.leetcode.linkelists;


public class RotateList {



    // O(n) time n - number of nodes

    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) return head;

        ListNode dummy = new ListNode(-1, head);

        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        k = k % n; // rotating by n is a no-op
        if (k == 0) return head;

        ListNode newTail = dummy;
        for (int i = 0; i < n - k; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = dummy.next;
        dummy.next = newHead;

        return dummy.next;
    }
    // O(nk) time n - number of nodes, k - number of rotation    // UNOPTIMAL
    // does not work for k=1 and n=1
    public ListNode rotateRightUnOptimal(ListNode head, int k) {
        ListNode dummy = new ListNode(-1, head);

        while (k > 0) {

            ListNode prev = dummy;
            ListNode last = dummy.next;

            while (last !=null && last.next!=null) {
                prev = last;
                last = last.next;
            }

            if(last == null)  break; // empty list

            last.next = dummy.next;
            dummy.next =  last;
            prev.next = null;

            k--;
        }

        return dummy.next;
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
