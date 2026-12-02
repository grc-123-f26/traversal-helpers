import java.util.HashSet;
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
    Set<Integer> result = new HashSet<>();

    if (root == null) {
        return result;
    }

    result.add(root.data);
    result.addAll(allValues(root.left));
    result.addAll(allValues(root.right));

    return result;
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
    Set<Integer> result = new HashSet<>();

    if (root == null) {
        return result;
    }

    if ((root.left != null && root.right == null) ||
        (root.left == null && root.right != null)) {
        result.add(root.data);
    }

    result.addAll(oneChildValues(root.left));
    result.addAll(oneChildValues(root.right));

    return result;
}

// Time complexity: O(n²) in the worst case,
// where n is the number of nodes in the tree.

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
    Set<Integer> result = new HashSet<>();
    collectEvens(root, result);
    return result.size();
}

private static void collectEvens(TreeNode root, Set<Integer> result) {
    if (root == null) {
        return;
    }

    if (root.data % 2 == 0) {
        result.add(root.data);
    }

    collectEvens(root.left, result);
    collectEvens(root.right, result);
}

// Time complexity: O(n) expected,
// where n is the number of nodes in the tree.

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
    Set<Integer> seen = new HashSet<>();
    return hasRepeatedValue(root, seen);
}

private static boolean hasRepeatedValue(TreeNode root, Set<Integer> seen) {
    if (root == null) {
        return false;
    }

    if (seen.contains(root.data)) {
        return true;
    }

    seen.add(root.data);

    return hasRepeatedValue(root.left, seen) ||
           hasRepeatedValue(root.right, seen);
}

// Time complexity: O(n) expected,
// where n is the number of nodes in the tree.
}