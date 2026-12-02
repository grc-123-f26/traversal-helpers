import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class Practice {

    /**
     * Returns a set containing every value held in the tree.
     *
     * Example:
     *            12
     *           /  \
     *         -7    30
     *         / \     \
     *        4   12    -7
     * returns {12, -7, 30, 4}
     *
     * @param root the root of a binary tree of integers; may be null
     * @return a set of all the values in the tree (in any order),
     *         or an empty set if root is null
     */
    public static Set<Integer> allValues(TreeNode root) {
        if (root == null) return new HashSet<>();
        Set<Integer> allValue = new HashSet<>();
        
        Set<Integer> left = allValues(root.left);
        for (int value : left) {
            allValue.add(value);
        }
        allValue.addAll(left);
        allValue.add(root.data);
        Set<Integer> right = allValues(root.right);
        allValue.addAll(right);

        return allValue;
    }

    /**
     * Returns a set containing the values of every node in the tree that
     * has exactly one child (a left child or a right child, but not both).
     *
     * Example:
     *            18
     *           /  \
     *          5    40
     *         /    /  \
     *       -9    11   2
     *               \
     *                26
     * returns {5, 11}
     * (18 and 40 have two children; -9, 26 and 2 have none)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return a set of the values of all one-child nodes (in any order),
     *         or an empty set if there are none or root is null
     */
    public static Set<Integer> oneChildValues(TreeNode root) {
        if (root == null) return new HashSet<>();
        Set<Integer> oneChild = new HashSet<>();

        Set<Integer> left = oneChildValues(root.left);
        Set<Integer> right = oneChildValues(root.right);
        // if (root.left == null && root.right == null) {
        //     return new HashSet<>();
        // } 

        if (root.left == null && root.right != null) {
            oneChild.add(root.data);
        }
        if (root.left != null && root.right == null) {
            oneChild.add(root.data);
        }   

        oneChild.addAll(left);
        oneChild.addAll(right);
        //helperOneChild(root, oneChild);
        return oneChild;

    }

    // private static void helperOneChild(TreeNode current, Set<Integer> result) {
    //     if (current == null) return;
    //     helperOneChild(current.left, result);
    //     result.add(current.data);
    //     helperOneChild(current.right, result);
    // }

    /**
     * Returns how many different even values are held in the tree.
     * An even value that appears more than once is only counted once.
     * Zero and negative numbers can be even.
     *
     * Example:
     *             8
     *           /   \
     *         -2     15
     *         / \      \
     *        8   3      -2
     *                   /
     *                  6
     * returns 3 (the unique even values are 8, -2 and 6)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return the number of unique even values in the tree,
     *         or 0 if there are none or root is null
     */
    public static int countUniqueEvens(TreeNode root) {
        Set<Integer> pickEvens = new HashSet<>();
        pickUniqueEvens(root, pickEvens);
        return pickEvens.size();
    }

    private static void pickUniqueEvens(TreeNode root, Set<Integer> pickEvens) {
        if (root == null) return;

        if (root.data % 2 == 0) {
            pickEvens.add(root.data);
        }

        pickUniqueEvens(root.left, pickEvens);
        pickUniqueEvens(root.right, pickEvens);
    }

    /**
     * Returns whether any value appears in more than one node of the tree.
     * The repeated nodes can be anywhere in the tree; they do not have to
     * be next to each other.
     *
     * Example:
     *           10
     *          /  \
     *        -4    23
     *        / \     \
     *       7   15    7
     * returns true (7 appears twice)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return true if some value appears more than once in the tree,
     *         false otherwise (including when root is null)
     */
    public static boolean hasRepeatedValue(TreeNode root) {
        return contains(root, new HashSet<>());
    }

    private static boolean contains(TreeNode root, Set<Integer> seen) {
        if (root == null) return false;
        if (!seen.add(root.data)) return true;

        return contains(root.left, seen) || contains(root.right, seen);

        
    }
}