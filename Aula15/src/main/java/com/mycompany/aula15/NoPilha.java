/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula15;

/**
 *
 * @author 1jean
 */
public class NoPilha {
    char caractere;
    NoPilha proximo; 

    public NoPilha(char caractere) {
        this.caractere = caractere;
        this.proximo = null;
    }
}
