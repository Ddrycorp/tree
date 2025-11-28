package trees_project;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        BinaryTree<String> tree = new BinaryTree<>("A", new
                BinaryTree<>("B", new BinaryTree<>("D"), new BinaryTree<>("E")),
                new BinaryTree<>("C", new BinaryTree<>("F"), new BinaryTree<>("G")));
        System.out.println(tree.asIndentedPreOrder(2));
        System.out.println(tree.prettyPrintWithSlashes());
        System.out.println(tree.preOrder());
        System.out.println(tree.inOrder());
        System.out.println(tree.postOrder());

        tree.printInOrder();

        System.out.println(tree.dfsPreOrderValues());
        System.out.println(tree.bfsValues());

        List<Integer> numbers = Arrays.asList(5, 3, 7, 3, 9, 5, 1, 7);

        List<Integer> duplicates = findDuplicates(numbers);
        System.out.println(duplicates);

    }
    public static <E extends Comparable<E>> List<E> findDuplicates(List<E> list) {
        AbstractBinarySearchTree<E> tree = new BinarySearchTree<>();
        List<E> duplicates = new ArrayList<>();

        for (E element : list) {
            if (tree.contains(element)) {
                if (!duplicates.contains(element)) {
                    duplicates.add(element);
                }
            } else {
                tree.insert(element);
            }
        }

        return duplicates;
    }
}
