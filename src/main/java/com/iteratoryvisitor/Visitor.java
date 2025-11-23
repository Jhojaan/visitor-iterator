/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public interface Visitor {
    void visit(Estudiante e);
    void visit(Docente d);
}
