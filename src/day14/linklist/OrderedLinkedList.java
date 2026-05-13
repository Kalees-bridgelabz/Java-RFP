package day14.linklist;

public class OrderedLinkedList <T extends Comparable<T>>{
    Node<T> head;

    public void add(T data) {

        Node<T> newNode = new Node<>(data);

        // empty list
        if (head == null) {
            head = newNode;
            return;
        }

        // insert at beginning
        if (head.data.compareTo(data) > 0) {

            newNode.next = head;
            head = newNode;

            return;
        }

        Node<T> temp = head;

        while (temp.next != null &&
                temp.next.data.compareTo(data) < 0) {

            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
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
