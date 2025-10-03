package edu.grinnell.csc207.genericslab;

import java.util.Arrays;

/**
 * An array-based implementation of a list.
 */
public class ArrayList<T> {

    private static final int INITIAL_SIZE = 8;
    private Object[] data;
    private int sz;

    /**
     * Constructs a new, empty array list.
     */
    public ArrayList() {
        this.data = new Object[INITIAL_SIZE];
        this.sz = 0;
    }

    private void ensureCapacity() {
        if (sz == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
    }

    /**
     * Adds <code>value</code> to the end of the list
     * 
     * @param value the value to add to the end of the list
     */
    public void add(T value) {
        ensureCapacity();
        data[sz++] = value;
    }

    /**
     * @return the number of elements in the list
     */
    public int size() {
        return sz;
    }

    /**
     * @param index the index of the element to retrieve
     * @return the value at the specified <code>index</code>
     */
    public T get(int index) {
        if (index < 0 || index >= sz) {
            throw new IndexOutOfBoundsException(index);
        }
        return (T) data[index];
    }

    /**
     * Removes the value at <code>index</code> from the list
     * 
     * @param index the index of the element to remove
     * @return the element at <code>index</code>
     */
    public T remove(int index) {
        if (index < 0 || index >= sz) {
            throw new IndexOutOfBoundsException(index);
        } else {
            T ret = (T) data[index];
            for (int i = index; i < data.length - 1; i++) {
                data[i] = data[i + 1];
            }
            sz -= 1;
            return ret;
        }
    }

    public void intersperse(T sep) {
        ArrayList new_data = new ArrayList();
        for (int i = 0; i < this.sz; i++) {
            new_data.add(data[i]);
            new_data.add(sep);
        }
    }

    /**
     * We cannot implement the maximum function, because the type of the elements in the ArrayList is generic.
     * @return
     */
    public T maximum() {
        throw new UnsupportedOperationException();
    }


    public String toString() {
        String fullString = "[" + data[0];
        for(int i=1; i < this.sz ; i++) {
            fullString = fullString + ", " + data[i];
        }
        fullString = fullString + "]";
        return fullString;
    }

    /**
     * We cannot implement insertionSort, because the type of the elements in the ArrayList is generic.
     */
    public void insertionSort() {
        throw new UnsupportedOperationException();
    }

}
