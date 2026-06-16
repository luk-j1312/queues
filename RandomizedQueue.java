import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {

    //  instance variable to store elements that will behave like a resizable
    //  array
    private Item[] rq;

    //  instance variable for number of elements in randomized queue
    private int n;

    //  construct an empty randomized queue
    public RandomizedQueue() {
        rq = (Item[]) new Object[2];
        n = 0;
    }

    //  is the randomized queue empty?
    public boolean isEmpty() {
        return n == 0;
    }

    //  return the number of items on the randomized queue
    public int size() {
        return n;
    }

    //  add the item
    public void enqueue(Item item) {
        if (item == null) throw new IllegalArgumentException("Invalid item.");

        if (n == rq.length) resize(2 * n);
        rq[n] = item;
        n++;
    }

    //  remove and return a random item
    public Item dequeue() {
        if (n == 0) throw new java.util.NoSuchElementException("Empty queue.");

        int i = StdRandom.uniformInt(n);
        Item deleteMe = rq[i];
        rq[i] = rq[n - 1];
        rq[n - 1] = null;
        n--;

        if ((n <= rq.length / 4) && (n > 0)) resize(rq.length / 2);
        return deleteMe;
    }

    //  return a random item (but do not remove it)
    public Item sample() {
        if (n == 0) throw new java.util.NoSuchElementException("Empty queue.");

        int i = StdRandom.uniformInt(size());
        return rq[i];
    }

    //  return an independent iterator over items in random order
    public Iterator<Item> iterator() {
        return new QueueIterator();
    }

    private class QueueIterator implements Iterator<Item> {

        //  initialize starting index at front
        private int current = 0;

        //  array for shuffled items
        private Item[] rqShuffled;

        //  maintain constant size in case n changes during iteration
        private final int iterateSize;

        //  iterator constructor
        public QueueIterator() {

            iterateSize = n;
            rqShuffled = (Item[]) new Object[iterateSize];

            //  copy existing elements before shuffling on array below
            for (int i = 0; i < iterateSize; i++) {
                rqShuffled[i] = rq[i];
            }

            for (int i = 0; i < iterateSize; i++) {

                //  picking index that duplicating elements
                int iRandom = i + StdRandom.uniformInt(iterateSize - i);
                Item swap = rqShuffled[i];
                rqShuffled[i] = rqShuffled[iRandom];
                rqShuffled[iRandom] = swap;
            }
        }

        public boolean hasNext() {
            return current < iterateSize;
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException("End of iteration.");
            return rqShuffled[current++];
        }
    }

    //  double array capacity when full, halve when at a quarter capacity
    private void resize(int cap) {
        Item[] copy = (Item[]) new Object[cap];
        for (int i = 0; i < n; i++) {
            copy[i] = rq[i];
        }
        rq = copy;
    }

    //  unit testing, code taken from assignment description
    public static void main(String[] args) {
        int n = 5;
        RandomizedQueue<Integer> queue = new RandomizedQueue<Integer>();
        for (int i = 0; i < n; i++) {
            queue.enqueue(i);
        }
        for (int a : queue) {
            for (int b : queue) {
                StdOut.print(a + "-" + b + " ");
            }
            StdOut.println();
        }

        System.out.println();

        int abc = 0;
        int acb = 0;
        int bac = 0;
        int bca = 0;
        int cab = 0;
        int cba = 0;
        RandomizedQueue<String> test = new RandomizedQueue<>();
        for (int i = 0; i < 6000; i++) {
            test.enqueue("A");
            test.enqueue("B");
            test.enqueue("C");
            StringBuilder result = new StringBuilder();
            for (int j = 0; j < 3; j++) {
                result.append(test.dequeue());
            }
            String compare = result.toString();
            if (compare.equals("ABC")) {
                abc++;
            }
            else if (compare.equals("ACB")) {
                acb++;
            }
            else if (compare.equals("BAC")) {
                bac++;
            }
            else if (compare.equals("BCA")) {
                bca++;
            }
            else if (compare.equals("CAB")) {
                cab++;
            }
            else if (compare.equals("CBA")) {
                cba++;
            }
        }
        System.out.println("ABC: " + abc + " trials");
        System.out.println("ACB: " + acb + " trials");
        System.out.println("BAC: " + bac + " trials");
        System.out.println("BCA: " + bca + " trials");
        System.out.println("CAB: " + cab + " trials");
        System.out.println("CBA: " + cba + " trials");
    }
}
