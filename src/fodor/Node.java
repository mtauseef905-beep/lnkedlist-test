package fodor;

public class Node<T> {
    private Node<T> next;
    private T value;

    public Node() {
        this.value = null;
        this.next = null;
    }

    public Node (T value) {
        this.value = value;
        this.next = null;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
