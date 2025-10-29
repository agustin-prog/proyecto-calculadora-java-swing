/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javacalculadoraproyecto;

import InterfazGUI.JFCalculadora;

/**
 *
 * @author agust
 */
public class JavaCalculadoraProyecto {

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new JFCalculadora().setVisible(true);
        });
    }
}
    
