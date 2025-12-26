package BTree;

public class Main {
    public static void main(String[] args) {

        IntCollection tree = new Tree();

        tree.add(10);
        tree.add(5);
        tree.add(15);
        tree.add(1);
        tree.add(7);
        tree.add(12);
        tree.add(20);

        System.out.println("Размер дерева: " + tree.size());
        System.out.println("Минимальный элемент: " + tree.min());
        System.out.println("Максимальный элемент: " + tree.max());

        String[] path = tree.path(3);

        System.out.print("Путь к 7: ");
        if (path.length == 0) {
            System.out.println("элемент не найден");
        } else {
            for (int i = 0; i < path.length; i++) {
                System.out.print(path[i] + " ");
            }
            System.out.println();
        }
    }
}
