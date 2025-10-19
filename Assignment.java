package Test;

import java.util.Arrays;
import java.util.EmptyStackException;

public class Assignment<T> {
    private static final int INIT_SIZE = 2;
    private int count;
    private T[] elements;
    public Assignment() {
        this(INIT_SIZE);
    }


    public Assignment(int capacity) {
        count = 0;
        elements = (T[]) new Object[capacity];
    }


    public int length() {
        return count;
    }


    public void push(T item) {
        if (count == elements.length) {
            resize();
        }
        elements[count++] = item;
    }


    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T temp = elements[--count];
        elements[count] = null;
        return temp;
    }


    public T top() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements[count - 1];
    }


    public boolean isEmpty() {
        return count == 0;
    }


    private void resize() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }


    public void show() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        System.out.println("The elements:");
        for (int i = 0; i < count; i++) {
            System.out.println(elements[i]);
        }
    }
}
