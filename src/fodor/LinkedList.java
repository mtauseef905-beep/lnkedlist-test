package fodor;

public class LinkedList<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }


     //add the specified element to the head of this list
    public void add(T element) {
        Node<T> temp = head;
        head = new Node<>(element);
        head.setNext(temp);

        if (isEmpty()) {
            tail = head;
        }
        size++;
    }


      //Inserts at index
    public void add(int index, T element) {
        if (index < 0 || index > size) {
            System.out.println("ERROR: invalid index");
        }
        else if (isEmpty() || index == 0) {
            add(element);
        }
        else if (index == size) {
            Node<T> temp = new Node<>(element);
            tail.setNext(temp);
            tail = temp;
            size++;
        }
        else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.getNext();
            }
            Node<T> temp = new Node<>(element);
            temp.setNext(current.getNext());
            current.setNext(temp);
            size++;
        }
    }


      //reverses the linked list

    public void reverse() {
        Node<T> prev = null;
        Node<T> current = head;
        Node<T> next;

        tail = head; // old head becomes new tail

        while (current != null) {
            next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
        }

        head = prev; // new head
    }


     //returns true if this list contains the element
    public boolean contains(T element) {
        if (element == null) return false;
        if (isEmpty()) return false;

        if (element.equals(head.getValue())) return true;

        Node<T> current = head;
        while (current.getNext() != null) {
            current = current.getNext();
            if (element.equals(current.getValue())) return true;
        }
        return false;
    }

    public T get(int index) {
        if (indexOutOfBounds(index)) {
            return null;
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    public T remove(int index) {
        if (indexOutOfBounds(index)) {
            return null;
        }

        if (size == 1 || index == 0) {
            T value = head.getValue();
            head = head.getNext();
            if (size == 1) tail = null;
            size--;
            return value;
        }

        if (index == size - 1) {
            T value = tail.getValue();
            Node<T> current = head;
            while (current.getNext() != tail) {
                current = current.getNext();
            }
            current.setNext(null);
            tail = current;
            size--;
            return value;
        }

        Node<T> current = head;
        Node<T> prev = null;
        for (int i = 0; i < index; i++) {
            prev = current;
            current = current.getNext();
        }
        T value = current.getValue();
        prev.setNext(current.getNext());
        size--;
        return value;
    }

    public boolean remove(T element) {
        if (isEmpty()) return false;
        if (element == null) return false;

        if (head.getValue().equals(element)) {
            head = head.getNext();
            size--;
            if (isEmpty()) tail = null;
            return true;
        }

        Node<T> current = head;
        Node<T> prev;

        while (current.getNext() != null) {
            prev = current;
            current = current.getNext();
            if (current.getValue().equals(element)) {
                prev.setNext(current.getNext());
                if (current == tail) tail = prev;
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() { return size; }

    @Override
    public String toString() {
        if (isEmpty()) return "";
        if (size == 1) return head.getValue().toString();

        StringBuilder sb = new StringBuilder();
        sb.append(head.getValue().toString()).append(" -> ");
        Node<T> current = head;

        while (current.getNext() != null) {
            current = current.getNext();
            sb.append(current.getValue().toString());
            if (current.getNext() != null) sb.append(" -> ");
        }
        return sb.toString();
    }

    private boolean indexOutOfBounds(int index) {
        return (index < 0 || index >= size);
    }

    private boolean isEmpty() {
        return size == 0;
    }
}
