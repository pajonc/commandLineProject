package com.chrzanop.coding.leetcode.linkelists;

public class AddTwoNumbers {

    public static void main(String[] args) {
        AddTwoNumbers solver = new AddTwoNumbers();

        // Test case 1: 342 + 465 = 807
        // l1: [2,4,3] (represents 342), l2: [5,6,4] (represents 465)
        ListNode l1 = createList(new int[]{2, 4, 3});
        ListNode l2 = createList(new int[]{5, 6, 4});
        ListNode result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 1: 342 + 465 = 807");
        printList(result1); // Expected: [7, 0, 8]

        // Test case 2: Different lengths - 99 + 1 = 100
        // l1: [9,9] (represents 99), l2: [1] (represents 1)
        l1 = createList(new int[]{9, 9});
        l2 = createList(new int[]{1});
        result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 2: 99 + 1 = 100");
        printList(result1); // Expected: [0, 0, 1]

        // Test case 3: 9999 + 9999 = 19998
        // l1: [9,9,9,9] (represents 9999), l2: [9,9,9,9] (represents 9999)
        l1 = createList(new int[]{9, 9, 9, 9});
        l2 = createList(new int[]{9, 9, 9, 9});
        result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 3: 9999 + 9999 = 19998");
        printList(result1); // Expected: [8, 9, 9, 9, 1]

        // Test case 4: Single digit - 5 + 5 = 10
        // l1: [5], l2: [5]
        l1 = createList(new int[]{5});
        l2 = createList(new int[]{5});
        result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 4: 5 + 5 = 10");
        printList(result1); // Expected: [0, 1]

        // Test case 5: 123 + 456 = 579
        // l1: [3,2,1] (represents 123), l2: [6,5,4] (represents 456)
        l1 = createList(new int[]{3, 2, 1});
        l2 = createList(new int[]{6, 5, 4});
        result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 5: 123 + 456 = 579");
        printList(result1); // Expected: [9, 7, 5]

        // Test case 6: 0 + 0 = 0
        // l1: [0], l2: [0]
        l1 = createList(new int[]{0});
        l2 = createList(new int[]{0});
        result1 = solver.addTwoNumbers(l1, l2);
        System.out.println("Test 6: 0 + 0 = 0");
        printList(result1); // Expected: [0]
    }

    private static ListNode createList(int[] values) {
        if (values.length == 0) return null;
        AddTwoNumbers solver = new AddTwoNumbers();
        ListNode head = solver.new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = solver.new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private static void printList(ListNode node) {
        System.out.print("[");
        while (node != null) {
            System.out.print(node.val);
            if (node.next != null) System.out.print(", ");
            node = node.next;
        }
        System.out.println("]");
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;

        while(l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if(l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if(l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            tail.next = new ListNode(sum % 10);
            tail = tail.next;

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
