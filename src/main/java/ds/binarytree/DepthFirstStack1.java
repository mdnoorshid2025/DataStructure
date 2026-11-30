package ds.binarytree;

import java.sql.Array;
import java.util.*;

/**
 * Problem: Traverse a binary tree using Depth-First Search (DFS) with an iterative stack approach.
 * Return all node values in the order they are visited.
 *
 * Time Complexity: O(n) - visit each node exactly once
 * Space Complexity: O(h) - stack height equals tree height (worst case O(n) for skewed tree)
 *
 * Logic: Use stack to simulate recursion. Push right child first, then left (so left is processed first).
 */
public class DepthFirstStack1 {

    public static  List<String>  depthFirstValues(Node<String> root){
       List<String> values = new ArrayList<>();
       if(root == null ){  // Edge case: empty tree
           return values;
       }

        Deque<Node<String>> stack = new ArrayDeque<>();
        stack.push(root);  // Start with root node

        while(!stack.isEmpty()){
            Node<String> current = stack.pop();  // Get top node (LIFO)
            values.add(current.val);  // Process current node

            // Push right first, then left - so left pops first (LIFO)
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }

        }
        return  values;
    }

    public static List<String> depthFirstValuesUsingRecursion(Node<String> root){
       List<String> values = new ArrayList<>();
        if(root == null) return values; // Base case: empty subtree

        // Recursively traverse left and right subtrees first (pre-order: root, left, right)
        List<String> leftValues = depthFirstValuesUsingRecursion(root.left);
        List<String> rightValues = depthFirstValuesUsingRecursion(root.right);
        
        // Add current node value, then combine results from subtrees
        values.add(root.val); // Process current node
        values.addAll(leftValues); // Append all values from left subtree
        values.addAll(rightValues); // Append all values from right subtree
        return values;
    }

    public static void main(String[] args) {
        Node<String> a = new Node<>("a");
        Node<String> b = new Node<>("b");
        Node<String> c = new Node<>("c");
        Node<String> d = new Node<>("d");
        Node<String> e = new Node<>("e");
        Node<String> f = new Node<>("f");

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.right = f;

//        System.out.println(depthFirstValues(a)); // [a, b, d, e, c, f]
        System.out.println(depthFirstValuesUsingRecursion(a)); // [a, b, d, e, c, f]

    }

}
