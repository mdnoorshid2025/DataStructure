package ds.binarytree;

import java.util.*;

/**
 * Problem: Traverse a binary tree using Breadth-First Search (BFS) with a queue.
 * Return all node values in the order they are visited (level by level).
 *
 * Time Complexity: O(n) - visit each node exactly once
 * Space Complexity: O(w) - queue width equals maximum nodes at any level (worst case O(n) for complete tree)
 *
 * Logic: Use queue to process nodes level by level. Add children to queue after processing parent.
 */
public class BreadthFirst2 {

    public static List<String> breadthFirstUsingQueue(Node<String> root){
        List<String> values = new ArrayList<>();
        if(root == null) return values; // Edge case: empty tree

        Queue<Node<String>> queue = new ArrayDeque<>();
        queue.offer(root); // Start with root node
        while(!queue.isEmpty()){
            Node<String> current = queue.poll(); // Remove front node (FIFO)(poll() will remove the item and return it but peek() will not remove the item from the queue)
            values.add(current.val); // Process current node

            // Add children to queue (left first, then right)
            if(current.left != null){
                queue.offer(current.left);
            }
            if(current.right != null){
                queue.offer(current.right);
            }
        }

        return values;
    }

    public static void main(String[] args) {
        Node<String> a = new Node<>("a");
        Node<String> b = new Node<>("b");
        Node<String> c = new Node<>("c");
        Node<String> d = new Node<>("d");
        Node<String> e = new Node<>("e");
        Node<String> f = new Node<>("f");
        Node<String> g = new Node<>("g");
        Node<String> h = new Node<>("h");

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.right = f;
        e.left = g;
        f.right = h;

        System.out.println(breadthFirstUsingQueue(a)); // ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h']
    }
}
