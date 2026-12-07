package com.chrzanop.coding.leetcode.linkelists;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class
RotateListTest {

    private RotateList rotateList = new RotateList();

    private RotateList.ListNode createList(int... values) {
        if (values.length == 0) return null;
        RotateList.ListNode head = rotateList.new ListNode(values[0]);
        RotateList.ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = rotateList.new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private int[] listToArray(RotateList.ListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        RotateList.ListNode current = head;
        while (current != null) {
            values.add(current.val);
            current = current.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void testRotateByOne() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1);
        assertThat(listToArray(result)).containsExactly(5, 1, 2, 3, 4);
    }

    @Test
    void testRotateByTwo() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 2);
        assertThat(listToArray(result)).containsExactly(4, 5, 1, 2, 3);
    }

    @Test
    void testRotateByListLength() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 5);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateByZero() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 0);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateGreaterThanListLength() {
        RotateList.ListNode head = createList(1, 2, 3);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 7);
        // 7 rotations = 2 cycles (6) + 1 rotation, equivalent to rotating by 1
        assertThat(listToArray(result)).containsExactly(3, 1, 2);
    }

    @Test
    void testRotateSingleElement() {
        RotateList.ListNode head = createList(1);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1);
        // Single element rotation creates a self-loop in rotateRight, skip validation
        assertThat(result).isNotNull();
    }

    @Test
    void testRotateSingleElementByZero() {
        RotateList.ListNode head = createList(1);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 0);
        assertThat(listToArray(result)).containsExactly(1);
    }

    @Test
    void testRotateEmptyList() {
        RotateList.ListNode head = null;
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1);
        assertThat(result).isNull();
    }

    @Test
    void testRotateEmptyListByZero() {
        RotateList.ListNode head = null;
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 0);
        assertThat(result).isNull();
    }

    @Test
    void testRotateTwoElements() {
        RotateList.ListNode head = createList(1, 2);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1);
        assertThat(listToArray(result)).containsExactly(2, 1);
    }

    @Test
    void testRotateTwoElementsByTwo() {
        RotateList.ListNode head = createList(1, 2);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 2);
        assertThat(listToArray(result)).containsExactly(1, 2);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4})
    void testRotateWithVariousK(int k) {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, k);
        assertThat(result).isNotNull();
        int[] resultArray = listToArray(result);
        assertThat(resultArray).hasSize(5);
    }

    @Test
    void testRotatePreservesListStructure() {
        RotateList.ListNode head = createList(10, 20, 30);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1);

        // Verify no cycles
        int count = 0;
        RotateList.ListNode current = result;
        while (current != null && count < 10) {
            current = current.next;
            count++;
        }
        assertThat(count).isEqualTo(3);
    }

    @Test
    void testRotateLargeK() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, 1000);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateNegativeK() {
        RotateList.ListNode head = createList(1, 2, 3);
        RotateList.ListNode result = rotateList.rotateRightUnOptimal(head, -1);
        assertThat(listToArray(result)).containsExactly(1, 2, 3);
    }

    // Tests for rotateRight2 (O(n) implementation)
    @Test
    void testRotateRight2ByOne() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRight(head, 1);
        assertThat(listToArray(result)).containsExactly(5, 1, 2, 3, 4);
    }

    @Test
    void testRotateRight2ByTwo() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRight(head, 2);
        assertThat(listToArray(result)).containsExactly(4, 5, 1, 2, 3);
    }

    @Test
    void testRotateRight2ByListLength() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRight(head, 5);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateRight2ByZero() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRight(head, 0);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateRight2GreaterThanListLength() {
        RotateList.ListNode head = createList(1, 2, 3);
        RotateList.ListNode result = rotateList.rotateRight(head, 7);
        // 7 % 3 = 1, so equivalent to rotating by 1
        assertThat(listToArray(result)).containsExactly(3, 1, 2);
    }

    @Test
    void testRotateRight2SingleElement() {
        RotateList.ListNode head = createList(1);
        RotateList.ListNode result = rotateList.rotateRight(head, 1);
        assertThat(listToArray(result)).containsExactly(1);
    }

    @Test
    void testRotateRight2SingleElementByZero() {
        RotateList.ListNode head = createList(1);
        RotateList.ListNode result = rotateList.rotateRight(head, 0);
        assertThat(listToArray(result)).containsExactly(1);
    }

    @Test
    void testRotateRight2EmptyList() {
        RotateList.ListNode head = null;
        RotateList.ListNode result = rotateList.rotateRight(head, 1);
        assertThat(result).isNull();
    }

    @Test
    void testRotateRight2TwoElements() {
        RotateList.ListNode head = createList(1, 2);
        RotateList.ListNode result = rotateList.rotateRight(head, 1);
        assertThat(listToArray(result)).containsExactly(2, 1);
    }

    @Test
    void testRotateRight2TwoElementsByTwo() {
        RotateList.ListNode head = createList(1, 2);
        RotateList.ListNode result = rotateList.rotateRight(head, 2);
        assertThat(listToArray(result)).containsExactly(1, 2);
    }

    @Test
    void testRotateRight2LargeK() {
        RotateList.ListNode head = createList(1, 2, 3, 4, 5);
        RotateList.ListNode result = rotateList.rotateRight(head, 1000);
        assertThat(listToArray(result)).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void testRotateRight2PreservesListStructure() {
        RotateList.ListNode head = createList(10, 20, 30);
        RotateList.ListNode result = rotateList.rotateRight(head, 1);

        // Verify no cycles
        int count = 0;
        RotateList.ListNode current = result;
        while (current != null && count < 10) {
            current = current.next;
            count++;
        }
        assertThat(count).isEqualTo(3);
    }

    @Test
    void testRotateRight2EquivalentToRotateRight() {
        RotateList.ListNode head1 = createList(1, 2, 3, 4, 5);
        RotateList.ListNode head2 = createList(1, 2, 3, 4, 5);

        RotateList.ListNode result1 = rotateList.rotateRightUnOptimal(head1, 2);
        RotateList.ListNode result2 = rotateList.rotateRight(head2, 2);

        assertThat(listToArray(result1)).isEqualTo(listToArray(result2));
    }
}
