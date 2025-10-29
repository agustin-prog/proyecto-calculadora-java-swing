/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author agust
 */
public class NodoNumerico extends Nodo {
    
    private double valor;

    public NodoNumerico(double valor) {
        this.valor = valor;
    }
    
    @Override
    public double evaluar(){
        return this.valor;
    }
    
    
}
