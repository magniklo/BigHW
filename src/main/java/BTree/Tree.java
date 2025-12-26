package BTree;

public class Tree implements IntCollection {
    private class Node {
        private int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        public String toString() {
            return String.valueOf(value);
        }
    }

    private Node root;
    private int size = 0;

    public String toString() {
        return print(root);
    }

    private String print(Node node){
        if (node == null){
            return "";
        }

        return node.value + print(node.left) + print(node.right)+ ", ";
    }

    public void add(int value) {
        if (root == null) {
            root = new Node(value);
        } else {
            add(value, root);
        }
        size++;
    }

    private void add(int value, Node node) {
        if (value <= node.value) {
            if (node.left == null) {
                Node newNode = new Node(value);
                node.left = newNode;
                return;
            } else if (value <= node.left.value) {
                add(value, node.left);
            } else {
                Node newNode = new Node(value);
                newNode.left = node.left;
                node.left = newNode;
            }
        } else {
            if (node.right == null) {
                Node newNode = new Node(value);
                node.right = newNode;
                return;
            } else if (value >= node.right.value) {
                add(value, node.right);
            } else {
                Node newNode = new Node(value);
                newNode.right = node.right;
                node.right = newNode;
            }
        }
    }

    public int size() {
        return size;
    }

    public int min() {
        if (root == null) {
            return 0;
        }

        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.value;
    }

    public int max() {
        if (root == null) {
            return 0;
        }

        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    public String[] path(int value) {
        String[] temp = new String[size];
        int index = 0;
        Node current = root;

        while (current != null) {

            if (current.value == value) {
                String[] path = new String[index];
                for (int i = 0; i < index; i++) {
                    path[i] = temp[i];
                }
                return path;
            }

            if (value < current.value) {
                temp[index++] = "L";
                current = current.left;
            } else if (value > current.value) {
                temp[index++] = "R";
                current = current.right;
            } else {
                break;
            }
        }

        return new String[0];
    }


}

