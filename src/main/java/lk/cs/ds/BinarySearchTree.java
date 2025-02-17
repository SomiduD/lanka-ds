package lk.cs.ds;

public class BinarySearchTree<T extends Comparable<T>> {
    private static class Node<T> {
        T value;
        Node<T> left;
        Node<T> right;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> root;
    private int size;

    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    public boolean insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Null values not allowed in BST");
        }
        int before = size;
        root = insertRec(root, value);
        return size > before;
    }

    private Node<T> insertRec(Node<T> node, T value) {
        if (node == null) {
            size++;
            return new Node<>(value);
        }
        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = insertRec(node.left, value);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, value);
        }
        // ignore duplicates
        return node;
    }

    public boolean contains(T value) {
        if (value == null) {
            return false;
        }
        Node<T> curr = root;
        while (curr != null) {
            int cmp = value.compareTo(curr.value);
            if (cmp == 0) {
                return true;
            }
            curr = cmp < 0 ? curr.left : curr.right;
        }
        return false;
    }

    public boolean delete(T value) {
        if (value == null) {
            return false;
        }
        int before = size;
        root = deleteRec(root, value);
        return size < before;
    }

    private Node<T> deleteRec(Node<T> node, T value) {
        if (node == null) {
            return null;
        }
        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = deleteRec(node.left, value);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, value);
        } else {
            // found the node to delete
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            // 2 children case: replace with inorder successor (smallest in right subtree)
            Node<T> successor = minNode(node.right);
            node.value = successor.value;
            node.right = deleteRec(node.right, successor.value);
        }
        return node;
    }

    public T findMin() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        return minNode(root).value;
    }

    public T findMax() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        Node<T> curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.value;
    }

    private Node<T> minNode(Node<T> node) {
        Node<T> curr = node;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr;
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node<T> node) {
        if (node == null) {
            return -1;
        }
        int leftH = heightRec(node.left);
        int rightH = heightRec(node.right);
        return 1 + (leftH > rightH ? leftH : rightH);
    }

    public MyArrayList<T> inOrder() {
        MyArrayList<T> result = new MyArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(Node<T> node, MyArrayList<T> out) {
        if (node == null) {
            return;
        }
        inOrderRec(node.left, out);
        out.add(node.value);
        inOrderRec(node.right, out);
    }

    public MyArrayList<T> preOrder() {
        MyArrayList<T> result = new MyArrayList<>();
        preOrderRec(root, result);
        return result;
    }

    private void preOrderRec(Node<T> node, MyArrayList<T> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        preOrderRec(node.left, out);
        preOrderRec(node.right, out);
    }

    public MyArrayList<T> postOrder() {
        MyArrayList<T> result = new MyArrayList<>();
        postOrderRec(root, result);
        return result;
    }

    private void postOrderRec(Node<T> node, MyArrayList<T> out) {
        if (node == null) {
            return;
        }
        postOrderRec(node.left, out);
        postOrderRec(node.right, out);
        out.add(node.value);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
