/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public class TreeSetIterator<E extends Element> implements Iterator<E> {
    private TreeSetCollection<E> collection;
    private int index = 0;
    private Object[] arr;

    public TreeSetIterator(TreeSetCollection<E> c) {
        this.collection = c;
        this.arr = c.toArray();
    }

    @Override
    public E getNext() {
        E e = (E) arr[index];
        index++;
        return e;
    }

    @Override
    public boolean hasMore() {
        return index < arr.length;
    }
}
