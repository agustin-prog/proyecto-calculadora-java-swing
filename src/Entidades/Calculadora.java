/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.List;
import java.util.Stack;

/**
 *
 * @author agust
 */
public class Calculadora implements IAdicionales{
    
    private String expresion;

    public Calculadora(String expresion) {
        this.expresion = expresion;
    }
    
    private void procesarOperador(Stack<Nodo> pilaOperandos, char operador) {
    Nodo derecha = pilaOperandos.pop(); // importante: primero derecha
    Nodo izquierda = pilaOperandos.pop();
    NodoOperacion nodo = new NodoOperacion(operador, izquierda, derecha);
    pilaOperandos.push(nodo);
}

/*
private Nodo construirArbol() {

    // Paso 2️⃣: creamos las dos pilas
    Stack<Nodo> pilaOperandos = new Stack<>();
    Stack<Character> pilaOperadores = new Stack<>();

     for (String token : IAdicionales.tokenizar(expresion)) {
         
        if (Character.isDigit(token.charAt(0))) {
            
            pilaOperandos.push(new NodoNumerico(Double.parseDouble(token)));
            
        } else if (token.equals("(")) {
            
            pilaOperadores.push('(');
            
        } else if (token.equals(")")) {
            
            while (!pilaOperadores.isEmpty() && pilaOperadores.peek() != '(' ){
                Nodo derecho = pilaOperandos.pop();
                Nodo izquierdo = pilaOperandos.pop();
                char op = pilaOperadores.pop();
                pilaOperandos.push(new NodoOperacion(op, izquierdo, derecho));
            }
             if (!pilaOperadores.isEmpty()) {
            pilaOperadores.pop(); // saca el '('
             }
        } else { // es un operador
            char op = token.charAt(0);
            while (!pilaOperadores.isEmpty() &&
                    NodoOperacion.prioridad(pilaOperadores.peek()) >= NodoOperacion.prioridad(op)) {
                Nodo derecho = pilaOperandos.pop();
                Nodo izquierdo = pilaOperandos.pop();
                pilaOperandos.push(new NodoOperacion(pilaOperadores.pop(), izquierdo, derecho));
            }
            pilaOperadores.push(op);
        }
    }

    while (!pilaOperadores.isEmpty()) {
        Nodo derecho = pilaOperandos.pop();
        Nodo izquierdo = pilaOperandos.pop();
        pilaOperandos.push(new NodoOperacion(pilaOperadores.pop(), izquierdo, derecho));
    }

    return pilaOperandos.pop(); // la raíz del árbol
}
*/
    
private Nodo construirArbol() {
    if (expresion == null || expresion.trim().isEmpty()) {
        throw new IllegalArgumentException("La expresión está vacía");
    }

    Stack<Nodo> pilaOperandos = new Stack<>();
    Stack<Character> pilaOperadores = new Stack<>();

    for (String token : IAdicionales.tokenizar(expresion)) {
        if (Character.isDigit(token.charAt(0))) {
            pilaOperandos.push(new NodoNumerico(Double.parseDouble(token)));

        } else if (token.equals("(")) {
            pilaOperadores.push('(');

        } else if (token.equals(")")) {
            while (!pilaOperadores.isEmpty() && pilaOperadores.peek() != '(') {
                if (pilaOperandos.size() < 2) {
                    throw new IllegalArgumentException("Expresión inválida: faltan operandos");
                }
                Nodo derecho = pilaOperandos.pop();
                Nodo izquierdo = pilaOperandos.pop();
                char op = pilaOperadores.pop();
                pilaOperandos.push(new NodoOperacion(op, izquierdo, derecho));
            }
            if (!pilaOperadores.isEmpty() && pilaOperadores.peek() == '(') {
                pilaOperadores.pop(); // saca el '('
            } else {
                throw new IllegalArgumentException("Paréntesis desbalanceados");
            }

        } else { // es un operador
            char op = token.charAt(0);
            while (!pilaOperadores.isEmpty() &&
                   NodoOperacion.prioridad(pilaOperadores.peek()) >= NodoOperacion.prioridad(op)) {
                if (pilaOperandos.size() < 2) {
                    throw new IllegalArgumentException("Expresión inválida: faltan operandos");
                }
                Nodo derecho = pilaOperandos.pop();
                Nodo izquierdo = pilaOperandos.pop();
                pilaOperandos.push(new NodoOperacion(pilaOperadores.pop(), izquierdo, derecho));
            }
            pilaOperadores.push(op);
        }
    }

    while (!pilaOperadores.isEmpty()) {
        if (pilaOperandos.size() < 2) {
            throw new IllegalArgumentException("Expresión inválida: faltan operandos");
        }
        Nodo derecho = pilaOperandos.pop();
        Nodo izquierdo = pilaOperandos.pop();
        pilaOperandos.push(new NodoOperacion(pilaOperadores.pop(), izquierdo, derecho));
    }

    if (pilaOperandos.isEmpty()) {
        throw new IllegalArgumentException("Expresión inválida: no se pudo construir el árbol");
    }

    return pilaOperandos.pop(); // la raíz del árbol
}
 
    
    
    

public double calcular() {
    Nodo raiz = construirArbol();  // 🔹 arma el árbol a partir de la expresión
    System.out.println(raiz);
    return raiz.evaluar();         // 🔹 evalúa recursivamente el resultado
}

public String getExpresion(){
    return this.expresion;
}
    }
    
    

