package ru.nazarovsa.livecodingtraining.binarytree;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class BinaryTreeTasks {

    /**
     * Задача 13. Has Path Sum
     * Дано бинарное дерево и целое число targetSum. Определить, существует ли путь
     * от корня до листа, такой что сумма всех значений узлов на этом пути равна targetSum.
     *
     * Лист - это узел, у которого нет дочерних узлов.
     *
     * Примеры:
     *
     * Дерево:      5
     *             / \
     *            4   8
     *           /   / \
     *          11  13  4
     *         / \      \
     *        7   2      1
     *
     * targetSum = 22 -> true (Путь 5->4->11->2 дает сумму 22)
     *
     * Дерево:    1
     *           / \
     *          2   3
     *
     * targetSum = 5 -> false
     */
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        throw new UnsupportedOperationException("Реализуй метод");
    }

    @Getter
    @Setter
    public static class TreeNode {
        private int val;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(int val) {
            this(val, null, null);
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
