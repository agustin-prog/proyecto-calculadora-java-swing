/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author agust
 */
public interface IAdicionales {
    
    /**
     *
     * @param caracter
     * @return
     */
    static boolean isNumero(char caracter){
        int codigoAscciCaracter = (int) caracter;
        
        if(codigoAscciCaracter >= 48 && codigoAscciCaracter <= 57){
        return true;
        }
    return false;
    }
    
    static boolean isNumero(String token) {
    try {
        Double.parseDouble(token);
        return true; // si se puede convertir a número, es número
    } catch (NumberFormatException e) {
        return false;
    }
}
    
    static boolean isNoDigito(char caracter){
        int codigoAscciCaracter = (int) caracter;
        
        if(codigoAscciCaracter < 40 || codigoAscciCaracter > 47){
        return true;
        }
    return false;
    }
        
    static List<String> tokenizar(String cadena) {
        
        String expresion = IAdicionales.normalizarCadena(cadena);
        
        List<String> tokens = new ArrayList<>();
        String numero = "";

        for (int i = 0; i < expresion.length(); i++) {
            char caracterActual = expresion.charAt(i);

            if (IAdicionales.isNumero(caracterActual)) {
                numero += caracterActual;
            } else {
                if (numero.length() > 0) {
                    tokens.add(numero);
                    numero = "";
                }

                if (!IAdicionales.isNoDigito(caracterActual)) {
                    tokens.add(String.valueOf(caracterActual));
                } else if (!Character.isWhitespace(caracterActual)) {
                    throw new IllegalArgumentException("Carácter inválido: " + caracterActual);
                }
            }
        }

        if (numero.length() > 0) {
            tokens.add(numero);
        }

        return tokens;
    }


        static boolean isOperador(String token) {
        return "+-*/()".contains(token);    
}
    
   static String normalizarCadena(String cadena){
       if (cadena == null) {
           return "";
       }
       StringBuilder sb = new StringBuilder(cadena.length());
        boolean normalizado = false;
        
       for (int i = 0; i < cadena.length(); i++) {
           normalizado = false;
           char c = cadena.charAt(i);
        switch (c) {
            case ',':           // coma -> punto decimal
                sb.append('.');
                break;
            case 'x': case 'X': // x o X -> *
                sb.append('*');
                break;
            case ' ':           // ignorar espacios
                break;
            default:
                sb.append(c);   // el carácter tal cual
        }
    }
    return sb.toString();
}
}
