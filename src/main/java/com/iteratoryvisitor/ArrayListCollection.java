/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
import java.util.ArrayList;

public class ArrayListCollection<E extends Element> implements IterableCollection<E> {
    private ArrayList<E> list;

    public ArrayListCollection(ArrayList<E> list) {
        this.list = list;
    }

    public E getAt(int index) { return list.get(index); }
    public int size() { return list.size(); }

    @Override
    public Iterator<E> createIterator() {
        return new ArrayListIterator<E>(this);
    }
}
