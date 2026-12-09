package com.chrzanop.coding.leetcode.linkelists;

public class PartitionList {

    public static void main(String[] args) {

        PartitionList solution = new PartitionList();

        // Create linked list: [1,4,3,2,5,2]
        PartitionList.ListNode head = solution.new ListNode(1);
        head.next = solution.new ListNode(4);
        head.next.next = solution.new ListNode(3);
        head.next.next.next = solution.new ListNode(2);
        head.next.next.next.next = solution.new ListNode(5);
        head.next.next.next.next.next = solution.new ListNode(2);
//        head.next.next.next.next.next.next = solution.new ListNode(6);


        ListNode result = solution.partitionAI(head, 3);
        System.out.println("Partitioned list: " + solution.printList(result));

    }

    private String printList(ListNode node) {
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val).append(" -> ");
            node = node.next;
        }
        sb.append("null");
        return sb.toString();
    }

    // O(n) time ,O(1) space
    public ListNode partitionAI(ListNode head, int x) {
        ListNode beforeHead = null, beforeTail = null;
        ListNode afterHead = null, afterTail = null;

        ListNode node = head;
        while (node != null) {
            ListNode next = node.next;  // save the rest of the list before rewiring
            node.next = null;           // detach this node

            if (node.val < x) {
                if (beforeTail == null) {
                    beforeHead = node;
                } else {
                    beforeTail.next = node;
                }
                beforeTail = node;
            } else {
                if (afterTail == null) {
                    afterHead = node;
                } else {
                    afterTail.next = node;
                }
                afterTail = node;
            }

            node = next;
        }

        if (beforeHead == null) {   // no nodes were less than x
            return afterHead;
        }

        beforeTail.next = afterHead;  // join the two partitions
        return beforeHead;
    }

    // O(n) time ,O(n) space
    public ListNode partition(ListNode head, int x) {

        ListNode dummy = new ListNode(-1, head);

        ListNode lessThanBucket = new ListNode();
        ListNode lessThanBucketDummy = lessThanBucket;
        ListNode greaterThanOrEqualBucket = new ListNode();
        ListNode greaterThanOrEqualBucketDummy = greaterThanOrEqualBucket;

        // traverse the singly-linked list
        while (head != null) {
            if (head.val < x) {
                lessThanBucket.next = new ListNode(head.val);
                lessThanBucket = lessThanBucket.next;
            } else {
                greaterThanOrEqualBucket.next = new ListNode(head.val);
                greaterThanOrEqualBucket = greaterThanOrEqualBucket.next;
            }
            head = head.next;
        }

        // prepare buckets
        lessThanBucketDummy = lessThanBucketDummy.next;
        greaterThanOrEqualBucketDummy = greaterThanOrEqualBucketDummy.next;

        ListNode dummyFoJoin = dummy;
        // join buckets
        // left
        while(lessThanBucketDummy !=null) {
            dummyFoJoin.next = lessThanBucketDummy;
            lessThanBucketDummy = lessThanBucketDummy.next;
            dummyFoJoin = dummyFoJoin.next;
        }
        //right
        while(greaterThanOrEqualBucketDummy!=null) {
            dummyFoJoin.next = greaterThanOrEqualBucketDummy;
            greaterThanOrEqualBucketDummy = greaterThanOrEqualBucketDummy.next;
            dummyFoJoin = dummyFoJoin.next;
        }

        dummyFoJoin.next = null;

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
