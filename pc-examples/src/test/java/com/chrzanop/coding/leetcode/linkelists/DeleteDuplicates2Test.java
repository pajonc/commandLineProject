package com.chrzanop.coding.leetcode.linkelists;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DeleteDuplicates2Test {

    DeleteDuplicates2 deleteDuplicates = new DeleteDuplicates2();

    private DeleteDuplicates2.ListNode createList(int... values) {
        if (values.length == 0) return null;
        DeleteDuplicates2.ListNode head = deleteDuplicates.new ListNode(values[0]);
        DeleteDuplicates2.ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = deleteDuplicates.new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private int[] listToArray(DeleteDuplicates2.ListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        DeleteDuplicates2.ListNode current = head;
        while (current != null) {
            values.add(current.val);
            current = current.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void testRemoveDuplicates2() {
        DeleteDuplicates2.ListNode head = createList(1, 1, 2, 3, 3, 4, 5);
        DeleteDuplicates2.ListNode result = deleteDuplicates.deleteDuplicates(head);
        assertThat(listToArray(result)).containsExactly( 2, 4, 5);
    }

}