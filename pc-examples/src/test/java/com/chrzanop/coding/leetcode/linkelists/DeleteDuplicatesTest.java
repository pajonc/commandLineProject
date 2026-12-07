package com.chrzanop.coding.leetcode.linkelists;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class DeleteDuplicatesTest {

    DeleteDuplicates deleteDuplicates = new DeleteDuplicates();

    private DeleteDuplicates.ListNode createList(int... values) {
        if (values.length == 0) return null;
        DeleteDuplicates.ListNode head = deleteDuplicates.new ListNode(values[0]);
        DeleteDuplicates.ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = deleteDuplicates.new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private int[] listToArray(DeleteDuplicates.ListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        DeleteDuplicates.ListNode current = head;
        while (current != null) {
            values.add(current.val);
            current = current.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void testRemoveDuplicates() {
        DeleteDuplicates.ListNode head = createList(1, 1, 2, 3, 3, 4, 5);
        DeleteDuplicates.ListNode result = deleteDuplicates.deleteDuplicates(head);
        assertThat(listToArray(result)).containsExactly( 1, 2, 3, 4, 5);
    }

}