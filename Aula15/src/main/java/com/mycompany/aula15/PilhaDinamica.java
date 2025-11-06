/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula15;

/**
 *
 * @author 1jean
 */
public class PilhaDinamica {
    private NoPilha topo;

    public PilhaDinamica() {
        this.topo = null;
    }

    
    public boolean isEmpty() {
        return this.topo == null;
    }

    
    public void push(char c) {
        NoPilha novoNo = new NoPilha(c);
        novoNo.proximo = this.topo; 
        this.topo = novoNo;        
    }

    
    public char pop() {
        if (isEmpty()) {
            
            return '\0'; 
        }
        
        char caractereDoTopo = this.topo.caractere;
        this.topo = this.topo.proximo; 
        return caractereDoTopo;
    }
}
