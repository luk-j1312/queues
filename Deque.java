import java.util.Iterator;
import java.util.NoSuchElementException;

//  Deque data structure implemented as a doubly-linked list
public class Deque<Item> implements Iterable<Item> {

    //  size of Deque
    private int n;

    //  first pointer reference in Deque (at the front)
    private Node first;

    //  last pointer reference in Deque (at the end)
    private Node last;

    private class Node {

        //  instance variable Item for Node, where a Node's item is the
        //  generic contained inside
        private Item item;

        //  instance variable to keep track of next Node to which the current
        //  Node under consideration points (in memory)
        private Node next;

        //  instance variable to keep track of previous Node to which the
        //  current Node under consideration points (in memory)
        private Node back;
    }


    //  construct an empty deque
    public Deque() {
        n = 0;
        first = null;
        last = null;
    }

    //  is the deque empty?
    public boolean isEmpty() {
        return n == 0;
    }

    //  return the number of items on the deque
    public int size() {
        return n;
    }

    //  add the item to the front
    public void addFirst(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Invalid item.");
        }

        Node add = new Node();
        add.item = item;
        add.next = first;
        add.back = null;

        if (isEmpty()) last = add;
        else first.back = add;
        first = add;
        n++;
    }

    //  add the item to the back
    public void addLast(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Invalid item.");
        }

        Node add = new Node();
        add.item = item;
        add.next = null;
        add.back = last;

        if (isEmpty()) first = add;
        else last.next = add;
        last = add;
        n++;
    }

    //  remove and return the item from the front
    public Item removeFirst() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Deque underflow.");
        }

        Item item = first.item;
        Node oldfirst = first;
        if (n == 1) {
            first = null;
            last = null;
        }
        else {
            first = first.next;
            first.back = null;
        }
        n--;
        oldfirst.item = null;   //  avoids loitering
        oldfirst.next = null;
        oldfirst.back = null;

        return item;
    }

    //  remove and return the item from the back
    public Item removeLast() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Deque underflow.");
        }

        Item item = last.item;
        Node oldlast = last;
        if (n == 1) {
            first = null;
            last = null;
        }
        else {
            last = last.back;
            last.next = null;
        }
        n--;
        oldlast.item = null;   //  avoids loitering
        oldlast.next = null;
        oldlast.back = null;

        return item;
    }

    //  return an iterator over items in order from front to back
    public Iterator<Item> iterator() {
        return new LinkedIterator();
    }

    private class LinkedIterator implements Iterator<Item> {

        //  Node to track 'current' position of iteration
        private Node current = first;

        public boolean hasNext() {
            return current != null;
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException("No more elements.");
            Item item = current.item;
            current = current.next;
            return item;
        }
    }

    //  unit testing
    public static void main(String[] args) {
        Deque<Integer> test = new Deque<>();

        //  test whether adding to the front followed by removing from the rear
        //  gives us the expected result of an empty deque
        for (int i = 1; i <= 10; i++) {
            test.addFirst(i);
        }
        StringBuilder resultOne = new StringBuilder();
        while (!test.isEmpty()) {
            resultOne.append(test.removeLast() + " ");
        }
        String compareOne = resultOne.toString();
        if (!compareOne.equals("1 2 3 4 5 6 7 8 9 10 ")) {
            System.out.println("Error");
        }
        else System.out.println("Success");

        //  test reverse process
        for (int i = 1; i <= 10; i++) {
            test.addLast(i);
        }
        StringBuilder resultTwo = new StringBuilder();
        while (!test.isEmpty()) {
            resultTwo.append(test.removeFirst() + " ");
        }
        String compareTwo = resultTwo.toString();
        if (!compareTwo.equals("1 2 3 4 5 6 7 8 9 10 ")) {
            System.out.println("Error");
        }
        else System.out.println("Success");

        //  test for-each loop
        for (int i = 1; i <= 10; i++) test.addFirst(i);
        StringBuilder resultThree = new StringBuilder();
        for (int num : test) {
            resultThree.append(num + " ");
        }
        String compareThree = resultThree.toString();
        if (!compareThree.equals("10 9 8 7 6 5 4 3 2 1 ")) {
            System.out.println("Error");
        }
        else System.out.println("Success");
    }
}
