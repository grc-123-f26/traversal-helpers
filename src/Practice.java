import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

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
        if (root == null) return new TreeSet<>();
        Set<Integer> allValues = new TreeSet<>();
        values(root, allValues);
        return allValues;
    }

    private static void values(TreeNode node, Set<Integer> result) {
        if (node == null) return;

        result.add(node.data);

        values(node.left, result);
        values(node.right, result);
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
        if (root == null) return new TreeSet<>();
        
        Set<Integer> val = new TreeSet<>();
        oneChild(root, val);
        return val;
    }

    private static void oneChild(TreeNode node, Set<Integer> values) {
        if (node == null) return;
        if (node.left == null && node.right != null || node.left != null && node.right == null) {
            values.add(node.data);
        }

        oneChild(node.left, values);
        oneChild(node.right, values);
    }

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
        if (root == null) return 0;
        Set<Integer> count = new HashSet<>();
        counter(root, count);
        return count.size();
    }

    private static void counter(TreeNode node, Set<Integer> values) {
        if (node == null) return;

        if (!values.contains(node.data) && node.data % 2 == 0) {
            values.add(node.data);
        }

        counter(node.left, values);
        counter(node.right, values);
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
        if (root == null) return false;
        Set<Integer> nums = new HashSet<>();
        return checker(root, nums);
    }

    private static boolean checker(TreeNode node, Set<Integer> values) {
        if (node == null) return false;

        if (values.contains(node.data)) {
            return true;
        }

        values.add(node.data);
        boolean leftTree = checker(node.left, values);
        boolean rightTree = checker(node.right, values);

        if (leftTree == true || rightTree == true) {
            return true;
        }

        return false;
    }
}