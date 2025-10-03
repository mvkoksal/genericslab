package edu.grinnell.csc207.genericslab;

import java.util.*;
/**
 * An Optional<@T> is either empty or holds a single value of type @T.
 * 
 * @param T the type of value potentially held by this <code>Optional</code>.
 */
public class Optional<T> {
    public T[] arr;
    public T value;

    private Optional(){
    }

    static <T> Optional<T> empty(){
        Optional<T> v = new Optional<T>();
        v.value = null;
        return v;
    }

    static <T> Optional<T> of(T value){
        Optional<T> v = new Optional<T>();
        v.value = value;
        return v;
    }

    public boolean isEmpty(){
        return (this.value == null);
    }

    public boolean isPresent(){
        return (this.value != null);
    }

    public T get(){
        if(this.isPresent()){
            return this.value;
        }
        throw new NoSuchElementException();
    }

    public T orElse(T other){
        if(this.isPresent()){
            return this.value;
        }
        return other;
    }
}
