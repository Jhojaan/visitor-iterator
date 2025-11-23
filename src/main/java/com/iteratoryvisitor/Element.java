/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.iteratoryvisitor;

/**
 *
 * @author jholi
 */
public interface Element {
    void accept(Visitor v);
}
