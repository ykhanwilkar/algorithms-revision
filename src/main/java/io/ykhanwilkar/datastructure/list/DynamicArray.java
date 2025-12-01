package io.ykhanwilkar.datastructure.list;

/**
 * Simple implementation of Array List with dynamic resizing.
 * @param <T>
 */
public class DynamicArray<T> {

    private Object[] array;
    private int size;
    private int capacity;
    
    public DynamicArray() {
        this.capacity = 10;
        this.array = new Object[capacity];
        this.size = 0;
    }

    public void add(T element) {
        if (capacity == size) {
            resize();
        }
        array[size++] = element;
    }

    private void resize() {
        capacity += 10;
        Object[] newArray = new Object[capacity];
        System.arraycopy(array, 0, newArray, 0, array.length);
        array = newArray;
    }
}
