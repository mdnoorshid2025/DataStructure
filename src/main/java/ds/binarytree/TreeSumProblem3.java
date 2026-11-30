package ds.binarytree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * PROBLEM STATEMENT:
 * Calculate the sum of all node values in a binary tree.
 *
 * This class demonstrates three different approaches to solve the tree sum problem:
 * 1. Iterative Depth-First Search (DFS) using a Stack
 * 2. Breadth-First Search (BFS) using a Queue
 * 3. Recursive Depth-First Search (DFS)
 *
 * Each approach traverses the binary tree and accumulates the values of all nodes.
 *
 * Example:
 *       3
 *      / \
 *    11   4
 *   / \   \
 *  4  -2   1
 *
 * Sum = 3 + 11 + 4 + 4 + (-2) + 1 = 21
 */
public class TreeSumProblem3 {

    /**
     * Calculates the sum of all node values using iterative DFS with a Stack.
     * 
     * Algorithm:
     * - Push root node onto stack
     * - While stack is not empty:
     *   - Pop the top node
     *   - Add its value to total sum
     *   - Push right child first (so left is processed first due to LIFO)
     *   - Push left child
     * 
     * Time Complexity: O(n) - visits each node exactly once
     * Space Complexity: O(h) - where h is the height of the tree (worst case O(n) for skewed tree)
     */
    public static int treeSumUsingDepthFirstValuesUsingStack(Node<Integer> root) {
        // Base case: empty tree has sum of 0
        if (root == null) return 0;
        
        int totalSum = 0;
        Deque<Node<Integer>> stack = new ArrayDeque<>();

        // Start traversal from root
        stack.push(root);

        while (!stack.isEmpty()) {
            // Remove and process the top node from stack
            Node<Integer> current = stack.pop();
            totalSum += current.val;

            // Push right child first so left is processed first (LIFO property)
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }

        return totalSum;
    }

    /**
     * Calculates the sum of all node values using BFS with a Queue.
     * 
     * Algorithm:
     * - Enqueue root node
     * - While queue is not empty:
     *   - Dequeue the front node
     *   - Add its value to total sum
     *   - Enqueue left child
     *   - Enqueue right child
     * 
     * Time Complexity: O(n) - visits each node exactly once
     * Space Complexity: O(w) - where w is the maximum width of the tree (worst case O(n) for complete tree)
     */
    public static int treeSumUsingBreadthFirstValuesUsingQueue(Node<Integer> root) {
        // Base case: empty tree has sum of 0
        if (root == null) return 0;
        
        Queue<Node<Integer>> queue = new ArrayDeque<>();
        queue.offer(root);
        int totalSum = 0;
        
        while (!queue.isEmpty()) {
            // Remove and process the front node from queue
            Node<Integer> current = queue.poll();
            totalSum += current.val;

            // Enqueue children for level-order traversal
            if (current.left != null) {
               queue.offer(current.left);
            }
            if (current.right != null) {
               queue.offer(current.right);
            }
        }
        return totalSum;
    }

    /**
     * Calculates the sum of all node values using recursive DFS.
     * 
     * Algorithm:
     * - Base case: if node is null, return 0
     * - Recursive case: return current node's value + sum of left subtree + sum of right subtree
     * 
     * Time Complexity: O(n) - visits each node exactly once
     * Space Complexity: O(h) - where h is the height of the tree due to call stack (worst case O(n) for skewed tree)
     */
    public static int treeSumUsingDepthFirstValuesUsingRecursion(Node<Integer> root){
        // Base case: empty tree has sum of 0
        if(root == null) return 0;
        
        // Recursive case: current value + sum of left subtree + sum of right subtree
        return root.val + treeSumUsingDepthFirstValuesUsingRecursion(root.left) + treeSumUsingDepthFirstValuesUsingRecursion(root.right);
    }

    /**
     * Main method to test all three tree sum approaches.
     * Constructs the following binary tree:
     *       3
     *      / \
     *    11   4
     *   / \   \
     *  4  -2   1
     * 
     * Expected output: 21 (all three methods should return the same result)
     */
    public static void main(String[] args) {
        // Create tree nodes
        Node<Integer> a = new Node<Integer>(3);
        Node<Integer> b = new Node<Integer>(11);
        Node<Integer> c = new Node<Integer>(4);
        Node<Integer> d = new Node<Integer>(4);
        Node<Integer> e = new Node<Integer>(-2);
        Node<Integer> f = new Node<Integer>(1);

        // Build the tree structure
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.right = f;

        // Test all three approaches - all should output 21
        System.out.println(treeSumUsingDepthFirstValuesUsingStack(a));    // DFS with Stack
        System.out.println(treeSumUsingBreadthFirstValuesUsingQueue(a));  // BFS with Queue
        System.out.println(treeSumUsingDepthFirstValuesUsingRecursion(a)); // Recursive DFS
    }

}
