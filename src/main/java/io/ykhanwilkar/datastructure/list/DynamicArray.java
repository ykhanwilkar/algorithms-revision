package io.ykhanwilkar.datastructure.list;

/**
 * Simple implementation of Array List with dynamic resizing.
 *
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

    public T get(int index) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) array[index];
    }

    public int size() {
        return size;
    }

    private void rearrange(int index) {
        for (int i = index, j = index + 1; i < size - 1 && j < size; i = i + 2, j = j + 2) {
            T tmp = (T) array[j];
            array[j] = array[i];
            array[i] = tmp;
        }
    }

    public T remove(int index) {
        if (size < 1)
            throw new IndexOutOfBoundsException("Array is empty");
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T element = (T) array[index];
        rearrange(index);
        size--;
        return element;
    }

    public T remove(T element) {
        if (size < 1)
            throw new IndexOutOfBoundsException("Array is empty");
        for (int i = 0; i < size; i++) {
            if (array[i].equals(element)) {
                rearrange(i);
                size--;
                return element;
            }
        }
        return null;
    }


    /**
     * clear()
     *
     * containsAll()
     *
     * equals()
     *
     * isEmpty()
     *
     * removeRange()
     *
     * replaceAll()
     *
     * subList()
     *
     * retainAll()
     * size()
     *
     * -----------Linked List-----------------
     *
     * getFirst()
     *
     * getLast()
     *
     * peek()
     *
     * poll()
     *
     * pop()
     *
     * push()
     *
     *
     * retainAll()
     * size()
     *
     *
     * --------------Set----------------------
     *
     * add()
     * addAll()
     * clear()
     * contains()
     * containsAll()
     * remove()
     * removeAll()
     * retainAll()
     * size()
     *
     * ---------------Stack-------------------
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     * ------------Queue----------------------
     * add()
     *
     * addLast()
     *
     * addFirst()
     *
     * contains()
     *
     * peek()
     *
     * getFirst()
     *
     * getLast()
     *
     * remove()
     *
     * remove(o)
     *
     * removeFirstOccurence()
     *
     * removeLastOccurence()
     *
     * size()
     */

}
