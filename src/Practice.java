import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
        Set<Integer> inorderList = new HashSet<>();
        helperDfs(root, inorderList);   // mutates the list
        return inorderList;
    }

    private static void helperDfs(TreeNode current, Set<Integer> inorderList) {
        if (current == null) return;
        helperDfs(current.left, inorderList);
        inorderList.add(current.data);
        helperDfs(current.right, inorderList);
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
        Set<Integer> childVal = new HashSet<>();
        if (root == null) return childVal;

        OneChildHelper(root.left, childVal);
        if ((root.left == null && root.right != null) || (root.left != null && root.right == null)) {
            childVal.add(root.data);
        }
        OneChildHelper(root.right, childVal);
        return childVal;
    }
    private static void OneChildHelper (TreeNode node, Set<Integer> oneSet) {
        if (node == null) return;
        OneChildHelper(node.left, oneSet);
        if ((node.left == null && node.right != null) || (node.left != null && node.right == null)) {
            oneSet.add(node.data);
        }
        OneChildHelper(node.right, oneSet);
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
        Set<Integer> evens = new HashSet<>();
        if (root == null) return 0;
        evenHelper(root.left, evens);
        if(root.data % 2 == 0) {
            evens.add(root.data);
        }
        evenHelper(root.right, evens);
        if(root.data % 2 == 0) {
            evens.add(root.data);
        }
        return evens.size();
    }
    private static void evenHelper(TreeNode node, Set<Integer> evenSet) {
        if (node == null) return;
        evenHelper(node.left, evenSet);
        if (node.data % 2 == 0) {
            evenSet.add(node.data);
        }
        evenHelper(node.right, evenSet);
        if (node.data % 2 == 0) {
            evenSet.add(node.data);
        }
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
        Set<Integer> uniques = new HashSet<>();
        boolean leftbool = uHelper(root.left, uniques);
        boolean thisbool = uniques.contains(root.data);
        uniques.add(root.data);
        boolean rightbool = uHelper(root.right, uniques);
        return leftbool || thisbool || rightbool;
    }
    private static boolean uHelper (TreeNode node, Set<Integer> uniques) {
        if (node == null) return false;
        boolean leftbool = uHelper(node.left, uniques);
        boolean thisbool = uniques.contains(node.data);
        uniques.add(node.data);
        boolean rightbool = uHelper(node.right, uniques);
        return leftbool || thisbool || rightbool;
    }
}