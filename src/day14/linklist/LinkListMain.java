package day14.linklist;

public class LinkListMain {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.create(56);
        list.create(30);
        list.create(70);

        list.add(70);
        list.add(30);
        list.add(56);

        list.append(56);
        list.append(30);
        list.append(70);

        //list.pop();

       // list.popLast();

        //list.display();


//        list.append(56);
//        list.append(70);
//
//        list.insertAfter(56, 30);

        list.insertAfter(30, 40);

        System.out.println("Before Delete:");
        list.display();

        list.delete(40);

        System.out.println("After Delete:");
        list.display();

        System.out.println("Size : " + list.size());

        boolean found = list.search(30);

        System.out.println("30 Found : " + found);


        list.display();

        OrderedLinkedList<Integer> ol =
                new OrderedLinkedList<>();

        ol.add(56);
        ol.add(30);
        ol.add(40);
        ol.add(70);

        ol.display();
    }
}
