/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula2.exercicio10;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula2Exercicio10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a,b,resultado;
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de a:"));
        b = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de b:"));

        resultado = a + b;
        
        if(resultado > 10){
            JOptionPane.showMessageDialog(null,"O resultado é: " + resultado);
        }
    
    }

}

