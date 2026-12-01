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
        Set<Integer> uniqueSet = new HashSet<>();
        return allValuesHelper(root, uniqueSet);
    }

    public static Set<Integer> allValuesHelper(TreeNode current, Set<Integer> set)
    {
        if (current == null)
        {
            return set;
        }
        if (!set.contains(current.data))
        {
            set.add(current.data);
        }
        allValuesHelper(current.left, set);
        allValuesHelper(current.right, set);
        return set;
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
        Set<Integer> oneChildSet = new HashSet<>();
        return oneChildValuesHelper(root, oneChildSet);
    }
    public static Set<Integer> oneChildValuesHelper (TreeNode current, Set<Integer> set)
    {
        if (current == null)
        {
            return set;
        }
        if ((current.left == null && current.right != null) || (current.left != null && current.right == null))
        {
            set.add(current.data);
        }
        oneChildValuesHelper(current.left, set);
        oneChildValuesHelper(current.right, set);
        return set;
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
        Set<Integer> uniqueEven = new HashSet<>();
        uniqueEven = countUniqueEvensHelper(root, uniqueEven);
        return uniqueEven.size();
    }
    public static Set<Integer> countUniqueEvensHelper(TreeNode current, Set<Integer> set)
    {
        if (current == null)
        {
            return set;
        }
        if (current.data % 2 == 0)
        {
            set.add(current.data);
        }
        countUniqueEvensHelper(current.left, set);
        countUniqueEvensHelper(current.right, set);
        return set;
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
        Set<Integer> booleanCheck = new HashSet<>();
        return hasRepeatedValueHelper(root, booleanCheck);
    }
    public static boolean hasRepeatedValueHelper(TreeNode current, Set<Integer> set)
    {
        if (current == null)
        {
            return false;
        }
        if (set.contains(current.data))
        {
            return true;
        }
        set.add(current.data);
        
        return hasRepeatedValueHelper(current.left, set) || hasRepeatedValueHelper(current.right, set);
    }

   
}