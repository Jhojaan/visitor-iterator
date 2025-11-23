/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
import java.util.TreeSet;

public class TreeSetCollection<E extends Element> implements IterableCollection<E> {
    private TreeSet<E> set;

    public TreeSetCollection(TreeSet<E> set) {
        this.set = set;
    }

    public Object[] toArray() { return set.toArray(); }

    @Override
    public Iterator<E> createIterator() {
        return new TreeSetIterator<E>(this);
    }
}
