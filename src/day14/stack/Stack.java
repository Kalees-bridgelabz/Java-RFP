package day14.stack;


import day14.linklist.LinkedList;

public class Stack<T> {

        LinkedList<T> list = new LinkedList<>();

        // Push operation
        public void push(T data) {
            list.add(data);
        }

        public void display() {
            list.display();
        }

    }