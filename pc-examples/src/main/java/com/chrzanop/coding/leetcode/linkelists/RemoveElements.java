package com.chrzanop.coding.leetcode.linkelists;

public class RemoveElements {

    public static void main(String[] args) {
        RemoveElements solution = new RemoveElements();

        // Create linked list: [1,2,6,3,4,5,6]
        ListNode head = solution.new ListNode(1);
        head.next = solution.new ListNode(2);
        head.next.next = solution.new ListNode(6);
        head.next.next.next = solution.new ListNode(3);
        head.next.next.next.next = solution.new ListNode(4);
        head.next.next.next.next.next = solution.new ListNode(5);
        head.next.next.next.next.next.next = solution.new ListNode(6);

        int val = 6;

        ListNode result = solution.removeElements(head, val);

        System.out.print("Result: [");
        ListNode current = result;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) System.out.print(",");
            current = current.next;
        }
        System.out.println("]");
    }

    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(-1, head);

        ListNode prevPointer = dummy;
        ListNode current = head;
        while(current != null) {
            if(current.val == val) {
                prevPointer.next = current.next;
            } else {
                prevPointer = current;
            }
            current = current.next;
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
