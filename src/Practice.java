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
        Set<Integer> x = new HashSet<>();
        y (root, x);
        return x;
    }

    private static void y (TreeNode current , Set<Integer>result){
        if(current == null) return ;
        result.add(current.data);
        y(current.left, result);
        y(current.right, result);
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
        Set<Integer> i = new HashSet<>();
        u (root, i);
        return i;
    }

    public static void u (TreeNode current, Set<Integer> result){
        if(current == null) return;

        if(current.left == null && current.right != null || current.left != null && current.right == null ){
            result.add(current.data);
        }

        u(current.left, result);
        u(current.right, result);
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
        collectEvens(root, evens);
        return evens.size();
    }

    private static void collectEvens(TreeNode node, Set<Integer> evens){
        if(node == null) return ;
        if(node.data % 2 == 0)
            evens.add(node.data);
        collectEvens(node.left, evens);
        collectEvens(node.right, evens);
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
        return hasRepeat(root, new HashSet<>());
    }

    private static boolean hasRepeat(TreeNode node, Set<Integer> seen){
        if(node == null) 
            return false;
        if(! seen.add(node.data))
            return true;
        
        return hasRepeat(node.left, seen) || hasRepeat(node.right, seen);
    }
}