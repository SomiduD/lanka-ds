package lk.cs.ds;

public class MyLinkedList<T> {
    private static class Node<T> {
        T value;
        Node<T> prev;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    public void add(T value) {
        addLast(value);
    }

    public void add(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        Node<T> curr = nodeAt(index);
        Node<T> node = new Node<>(value);
        node.prev = curr.prev;
        node.next = curr;
        curr.prev.next = node;
        curr.prev = node;
        size++;
    }

    public T get(int index) {
        return nodeAt(index).value;
    }

    public T getFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        return head.value;
    }

    public T getLast() {
        if (tail == null) {
            throw new IllegalStateException("List is empty");
        }
        return tail.value;
    }

    public T removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        T val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return val;
    }

    public T removeLast() {
        if (tail == null) {
            throw new IllegalStateException("List is empty");
        }
        T val = tail.value;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        return val;
    }

    public T remove(int index) {
        Node<T> target = nodeAt(index);
        if (target == head) {
            return removeFirst();
        }
        if (target == tail) {
            return removeLast();
        }
        target.prev.next = target.next;
        target.next.prev = target.prev;
        size--;
        return target.value;
    }

    public boolean removeValue(T value) {
        Node<T> curr = head;
        int idx = 0;
        while (curr != null) {
            if (value == null ? curr.value == null : value.equals(curr.value)) {
                remove(idx);
                return true;
            }
            curr = curr.next;
            idx++;
        }
        return false;
    }

    public boolean contains(T value) {
        Node<T> curr = head;
        while (curr != null) {
            if (value == null ? curr.value == null : value.equals(curr.value)) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    private Node<T> nodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        // start from head or tail depending on which side is closer
        Node<T> curr;
        if (index < size / 2) {
            curr = head;
            for (int i = 0; i < index; i++) {
                curr = curr.next;
            }
        } else {
            curr = tail;
            for (int i = size - 1; i > index; i--) {
                curr = curr.prev;
            }
        }
        return curr;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> curr = head;
        while (curr != null) {
            sb.append(curr.value);
            if (curr.next != null) {
                sb.append(" <-> ");
            }
            curr = curr.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
