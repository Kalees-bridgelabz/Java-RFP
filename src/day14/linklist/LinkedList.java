package day14.linklist;

public class LinkedList<T> {

    Node<T> head;
    Node<T> tail;

    public void create(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        } else {

            Node<T> temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
    }

    public void add(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void append(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void insertAfter(T key, T data) {

        Node<T> temp = head;

        while (temp != null) {

            if (temp.data.equals(key)) {

                Node<T> newNode = new Node<>(data);

                newNode.next = temp.next;
                temp.next = newNode;

                return;
            }

            temp = temp.next;
        }
    }

    public T pop() {

        if (head == null) {
            return null;
        }

        T data = head.data;
        head = head.next;

        return data;
    }

    public T popLast() {

        if (head == null) {
            return null;
        }

        if (head.next == null) {

            T data = head.data;
            head = null;

            return data;
        }

        Node<T> temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        T data = temp.next.data;

        temp.next = null;

        return data;
    }

    public boolean search(T key) {

        Node<T> temp = head;

        while (temp != null) {

            if (temp.data.equals(key)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    public void delete(T key) {

        if (head == null) {
            return;
        }

        if (head.data.equals(key)) {
            head = head.next;
            return;
        }

        Node<T> temp = head;

        while (temp.next != null &&
                !temp.next.data.equals(key)) {

            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    public int size() {

        int count = 0;

        Node<T> temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }



        public void display() {

        Node<T> temp = head;

        while (temp != null) {

            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}
