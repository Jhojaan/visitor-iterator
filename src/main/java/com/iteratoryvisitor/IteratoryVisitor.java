/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
import java.util.*;

public class IteratoryVisitor {
    public static void main(String[] args) {
        ArrayList<Element> arr = new ArrayList<>();
        arr.add(new Estudiante("100","Luis","Dir1", Arrays.asList("111")));
        arr.add(new Docente("2000","Maria","Dir2", Arrays.asList("222")));

        ArrayListCollection<Element> col1 = new ArrayListCollection<>(arr);
        Iterator<Element> it1 = col1.createIterator();

        Visitor v = new ConcreteVisitor();
        while(it1.hasMore()) it1.getNext().accept(v);

        TreeSet<Element> set = new TreeSet<>((a,b)-> a.hashCode()-b.hashCode());
        set.add(new Estudiante("300","Ana","Dir3", Arrays.asList("333")));
        set.add(new Docente("4000","Jose","Dir4", Arrays.asList("444")));

        TreeSetCollection<Element> col2 = new TreeSetCollection<>(set);
        Iterator<Element> it2 = col2.createIterator();
        while(it2.hasMore()) it2.getNext().accept(v);
    }
}
