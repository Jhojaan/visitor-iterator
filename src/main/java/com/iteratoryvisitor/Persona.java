/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public abstract class Persona implements Element {
    protected String codigo;
    protected String nombres;
    protected String direccion;
    protected java.util.List<String> telefonos;

    public Persona(String codigo, String nombres, String direccion, java.util.List<String> telefonos) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.direccion = direccion;
        this.telefonos = telefonos;
    }
}
