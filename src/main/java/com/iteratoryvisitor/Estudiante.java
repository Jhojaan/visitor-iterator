/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public class Estudiante extends Persona {
    public Estudiante(String codigo, String nombres, String direccion, java.util.List<String> telefonos) {
        super(codigo, nombres, direccion, telefonos);
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }
}
