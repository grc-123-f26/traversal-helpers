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
        Set<Integer> values = new HashSet<>();
        if (root == null) return new HashSet<>();   
        helperAV(root, values);

        return values;
    }
    private static void helperAV(TreeNode current, Set<Integer> result) {
        if(current == null) {
            return;
        }
        result.add(current.data);
        helperAV(current.left, result);
        helperAV(current.right, result);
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
        //left || right one child
        if (root == null) return new HashSet<Integer>();
        Set<Integer> values = new HashSet<>();
        helperOCV(root, values);

        return values;
    }
    private static void helperOCV(TreeNode current, Set<Integer> result) {
        if (current == null) return;
        if (current.left != null && current.right == null) {
            result.add(current.data);
        }
        if (current.left == null && current.right != null) {
            result.add(current.data);
        }
        helperOCV(current.left, result);
        helperOCV(current.right, result);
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
        //if (root.data %2 == 0) add to set
        if (root == null) {return 0;}
        Set<Integer> values = new HashSet<>();
        helperCUE(root, values);
        return values.size();
    }
    private static void helperCUE(TreeNode current, Set<Integer> result) {
        if (current==null) {return;}
        if (current.data % 2 == 0) {
            result.add(current.data);
        }
        helperCUE(current.left, result);
        helperCUE(current.right, result);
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
        if (root == null) {return false;}
        Set<Integer> values = new HashSet<>();
        return helperHRV(root, values);
    }
    private static boolean helperHRV(TreeNode current, Set<Integer> result) {
        //check if it can add the value
        if (current == null) {return false;}
        if (!result.add(current.data)) {
            return true;
        }
        return helperHRV(current.left, result) || helperHRV(current.right, result);
    }
}