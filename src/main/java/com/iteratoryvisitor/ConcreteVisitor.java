/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public class ConcreteVisitor implements Visitor {
    @Override
    public void visit(Estudiante e) {
        System.out.println("Validando estudiante: " + e.nombres);
    }

    @Override
    public void visit(Docente d) {
        System.out.println("Validando docente: " + d.nombres);
    }
}
