package trees_project;
import java.util.*;
import java.util.function.Consumer;



public class BinaryTree<E> implements AbstractBinaryTree<E> {
    private E key;
    private BinaryTree<E> left;
    private BinaryTree<E> right;

    public BinaryTree(E key) { this.key = key; }
    public BinaryTree(E key, BinaryTree<E> left, BinaryTree<E> right) {
        this.key = key; this.left = left; this.right = right;
    }

    @Override public E getKey() { return key; }
    @Override public BinaryTree<E> getLeft() { return left; }
    @Override public BinaryTree<E> getRight() { return right; }
    @Override public void setKey(E key) { this.key = key; }

    @Override public String asIndentedPreOrder(int indent) {
        StringBuilder sb = new StringBuilder();
        char[] space = new char[indent * 2]; Arrays.fill(space, ' ');
        sb.append(new String(space)).append(key).append("\n");
        if (left != null) sb.append(left.asIndentedPreOrder(indent + 1));
        if (right != null) sb.append(right.asIndentedPreOrder(indent + 1));
        return sb.toString();
    }

    @Override public List<AbstractBinaryTree<E>> preOrder() {
        List<AbstractBinaryTree<E>> res = new ArrayList<>();
        preOrderDfs(this, res);
        return res;
    }
    private void preOrderDfs(BinaryTree<E> node, List<AbstractBinaryTree<E>> res) {
        if (node == null) return;
        res.add(node);
        preOrderDfs(node.left, res);
        preOrderDfs(node.right, res);
    }

    @Override public List<AbstractBinaryTree<E>> inOrder() {
        List<AbstractBinaryTree<E>> res = new ArrayList<>();
        inOrderDfs(this, res);
        return res;
    }
    private void inOrderDfs(BinaryTree<E> node, List<AbstractBinaryTree<E>> res) {
        if (node == null) return;
        inOrderDfs(node.left, res);
        res.add(node);
        inOrderDfs(node.right, res);
    }

    @Override public List<AbstractBinaryTree<E>> postOrder() {
        List<AbstractBinaryTree<E>> res = new ArrayList<>();
        postOrderDfs(this, res);
        return res;
    }
    private void postOrderDfs(BinaryTree<E> node, List<AbstractBinaryTree<E>> res) {
        if (node == null) return;
        postOrderDfs(node.left, res);
        postOrderDfs(node.right, res);
        res.add(node);
    }

    @Override public void forEachInOrder(Consumer<E> consumer) {
        for (AbstractBinaryTree<E> n : inOrder()) consumer.accept(n.getKey());
    }

    public List<E> dfsPreOrderValues() {
        List<E> out = new ArrayList<>();
        for (AbstractBinaryTree<E> n : preOrder()) out.add(n.getKey());
        return out;
    }
    public List<E> bfsValues() {
        List<E> res = new ArrayList<>();
        Queue<BinaryTree<E>> q = new ArrayDeque<>();
        q.add(this);
        while (!q.isEmpty()) {
            BinaryTree<E> cur = q.poll();
            if (cur == null) continue;
            res.add(cur.key);
            if (cur.left != null) q.add(cur.left);
            if (cur.right != null) q.add(cur.right);
        }
        return res;
    }

    public void printInOrder() {
        forEachInOrder(System.out::println);
    }

    public String prettyPrintWithSlashes() {
        StringBuilder sb = new StringBuilder();
        buildPrettyString(this, sb, "", false, true);
        return sb.toString();
    }

    private void buildPrettyString(BinaryTree<E> node, StringBuilder sb, String prefix, boolean isLeft, boolean isRoot) {
        if (node == null) return;

        if (node.right != null) {
            buildPrettyString(node.right, sb, prefix + (isRoot ? "    " : isLeft ? "│   " : "    "), false, false);
        }

        sb.append(prefix);
        if (!isRoot) {
            sb.append(isLeft ? "\\-- " : "/-- ");
        }
        sb.append(node.key).append("\n");

        if (node.left != null) {
            buildPrettyString(node.left, sb, prefix + (isRoot ? "    " : isLeft ? "    " : "│   "), true, false);
        }
    }

    @Override
    public String toString(){
        return key.toString();
    }
}
