package trees_project;

import java.util.*;


public class BinarySearchTree<E extends Comparable<E>> implements AbstractBinarySearchTree<E> {
    private Node<E> root;

    public BinarySearchTree() {
        this.root = null;
    }

    public BinarySearchTree(Node<E> root) {
        this.root = root;
    }

    @Override
    public void insert(E element) {
        root = insertHelper(root, element);
    }

    private Node<E> insertHelper(Node<E> node, E element) {
        if (node == null) {
            return new Node<>(element);
        }

        int cmp = element.compareTo(node.value);
        if (cmp < 0) {
            node.leftChild = insertHelper(node.leftChild, element);
        } else if (cmp > 0) {
            node.rightChild = insertHelper(node.rightChild, element);
        }
        return node;
    }

    @Override
    public boolean contains(E element) {
        return containsHelper(root, element);
    }

    private boolean containsHelper(Node<E> node, E element) {
        if (node == null) {
            return false;
        }

        int cmp = element.compareTo(node.value);
        if (cmp < 0) {
            return containsHelper(node.leftChild, element);
        } else if (cmp > 0) {
            return containsHelper(node.rightChild, element);
        } else {
            return true;
        }
    }

    @Override
    public AbstractBinarySearchTree<E> search(E element) {
        Node<E> foundNode = searchHelper(root, element);
        if (foundNode != null) {
            return new BinarySearchTree<>(foundNode);
        } else {
            return new BinarySearchTree<>();
        }
    }

    private Node<E> searchHelper(Node<E> node, E element) {
        if (node == null) {
            return null;
        }

        int cmp = element.compareTo(node.value);
        if (cmp < 0) {
            return searchHelper(node.leftChild, element);
        } else if (cmp > 0) {
            return searchHelper(node.rightChild, element);
        } else {
            return node;
        }
    }

    @Override
    public Node<E> getRoot() {
        return root;
    }

    @Override
    public Node<E> getLeft() {
        return root != null ? root.leftChild : null;
    }

    @Override
    public Node<E>  getRight() {
        return root != null ? root.rightChild : null;
    }

    @Override
    public E getValue() {
        return root != null ? root.value : null;
    }
}