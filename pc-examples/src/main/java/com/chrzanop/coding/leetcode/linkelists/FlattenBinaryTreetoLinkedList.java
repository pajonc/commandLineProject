package com.chrzanop.coding.leetcode.linkelists;

import java.util.ArrayDeque;
import java.util.Deque;

public class FlattenBinaryTreetoLinkedList {

    private TreeNode prev = null;

    public static void main(String[] args) {
        FlattenBinaryTreetoLinkedList solution = new FlattenBinaryTreetoLinkedList();

        // Build tree:      1
        //                 / \
        //                2   5
        //               / \   \
        //              3   4   6
        TreeNode root = new FlattenBinaryTreetoLinkedList().new TreeNode(1);
        root.left = new FlattenBinaryTreetoLinkedList().new TreeNode(2);
        root.right = new FlattenBinaryTreetoLinkedList().new TreeNode(5);
        root.left.left = new FlattenBinaryTreetoLinkedList().new TreeNode(3);
        root.left.right = new FlattenBinaryTreetoLinkedList().new TreeNode(4);
        root.right.right = new FlattenBinaryTreetoLinkedList().new TreeNode(6);

        System.out.println("Before flatten:");
        printTree(root);
        System.out.println("-----------------------");
        solution.flattenPreOrderWithPointer(root);  // actually post order
//        solution.flattenRecursive(root);
//        solution.flattenIterative(root);
        System.out.println("\nAfter flatten (right-linked list in pre-order):");
        printLinkedList(root);
    }


    // Reverse pre-order with a running pointer
    // Złożoność czasowa to O(n), a pamięciowa O(h) ze względu na stos rekurencji
    public void flattenPreOrderWithPointer(TreeNode node) {
        if(node == null) return;

        flattenPreOrderWithPointer(node.right);
        flattenPreOrderWithPointer(node.left);

        node.right = prev;
        node.left = null;
        prev = node;
    }


     // Recursive approach:
     //Złożoność czasowa to O(n), a pamięciowa O(h) ze względu na stos rekurencji
    public TreeNode flattenRecursive(TreeNode root) {
        if (root == null) return null;
        if (root.left == null && root.right == null) return root;

        TreeNode leftTail = flattenRecursive(root.left);
        TreeNode rightTail = flattenRecursive(root.right);

        if (root.left != null) {
            leftTail.right = root.right;
            root.right = root.left;
            root.left = null;
        }

        return rightTail != null ? rightTail : leftTail;
    }

    // Iterative with a stack
    // Złożoność czasowa to O(n), a pamięciowa O(h) ze względu na stos
    public void flattenIterative(TreeNode root) {
        if (root == null) {
            return;
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        TreeNode prev = null;

        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();

            // Push right first so the left child is popped (processed) next.
            if (curr.right != null) {
                stack.push(curr.right);
            }
            if (curr.left != null) {
                stack.push(curr.left);
            }

            // Link the previous node to the current one.
            if (prev != null) {
                prev.right = curr;
                prev.left = null;
            }
            prev = curr;
        }

        // The last node in the list must also have a null left pointer.
        prev.left = null;
    }

    private static void printTree(TreeNode node) {
        if (node == null) return;
        System.out.println(node.val);
        if (node.left != null || node.right != null) {
            System.out.print("  left: ");
            System.out.println(node.left != null ? node.left.val : "null");
            System.out.print("  right: ");
            System.out.println(node.right != null ? node.right.val : "null");
        }
        printTree(node.left);
        printTree(node.right);
    }

    private static void printLinkedList(TreeNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.right;
            if (node != null) System.out.print(" -> ");
        }
        System.out.println();
    }

    
      public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
}
