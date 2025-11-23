/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public class ArrayListIterator<E extends Element> implements Iterator<E> {
    private ArrayListCollection<E> collection;
    private int index = 0;

    public ArrayListIterator(ArrayListCollection<E> c) {
        this.collection = c;
    }

    @Override
    public E getNext() {
        E e = collection.getAt(index);
        index++;
        return e;
    }

    @Override
    public boolean hasMore() {
        return index < collection.size();
    }
}
