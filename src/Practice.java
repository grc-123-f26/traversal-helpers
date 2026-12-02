import java.util.Set;
import java.util.HashSet;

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
        helperAllValues(root, values);
        return values;
    }

    public static void helperAllValues(TreeNode current, Set<Integer> s)
    {
        if(current == null) return;
        s.add(current.data);
        helperAllValues(current.left, s);
        helperAllValues(current.right, s);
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
        Set<Integer> values = new HashSet<>();
        helperOneChildValues(root, values);
        return values;
    }

    public static void helperOneChildValues(TreeNode current, Set<Integer> s)
    {
        if(current == null) return;

        if(current.left != null && current.right == null || current.left == null && current.right != null)
        {
            s.add(current.data);
        }    

        helperOneChildValues(current.left, s);
        helperOneChildValues(current.right, s);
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
        Set<Integer> even = new HashSet<>();
        helperCountUniqueEvens(root, even);
        return even.size();
    }

    public static void helperCountUniqueEvens(TreeNode current, Set<Integer> even)
    {
        if(current == null) return;
        
        if(current.data % 2 == 0)
        {
            even.add(current.data);
        }

        helperCountUniqueEvens(current.left, even);
        helperCountUniqueEvens(current.right, even);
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
        Set<Integer> values = new HashSet<>();
        return helperHasRepeatedValue(root, values);
    }

    public static boolean helperHasRepeatedValue(TreeNode current, Set<Integer> values)
    {
        if(current == null) return false;

        if(values.contains(current.data))
        {
            return true;
        }

        else
        {
            values.add(current.data);
        }

        boolean left = helperHasRepeatedValue(current.left, values);
        boolean right = helperHasRepeatedValue(current.right, values);

        return left || right;
    }
}