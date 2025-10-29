/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author agust
 */
public class NodoOperacion extends Nodo {
    
    private char simboloOperativo;
    private Nodo isquierdo;
    private Nodo derecho;

    public NodoOperacion(char simboloOperativo, Nodo isquierdo, Nodo derecho) {
        this.simboloOperativo = simboloOperativo;
        this.isquierdo = isquierdo;
        this.derecho = derecho;
    }
    
    @Override
    public double evaluar(){
        double resultadoOperacion = 0;
        double isq = this.isquierdo.evaluar();
        double der = this.derecho.evaluar();
        
        switch(this.simboloOperativo){
            case '+':
                resultadoOperacion = isq + der;
                break;
            case '-':
                resultadoOperacion = isq - der;
                break;
            case '*':
                resultadoOperacion = isq * der;
                break;
            case '/':
            if (der == 0){
                throw new ArithmeticException("Error: división por cero");
            }
            return isq / der;
            
            default:
            throw new IllegalArgumentException("Operador desconocido: " + simboloOperativo);
        }
        return resultadoOperacion;
    }
    
   public static int prioridad(char operador) {
    switch (operador) {
        case '+':
        case '-':
            return 1;
        case '*':
        case '/':
            return 2;
        default:
            return 0;
    }
}
    
}
