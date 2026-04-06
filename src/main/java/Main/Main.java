/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;

import javax.swing.JOptionPane;

/**
 *
 * @author 1072616331
 */
public class Main {

    public static void main(String[] args) {
        String frase =  JOptionPane.showInputDialog("Digite uma frase");
        int vezes = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de vezes que você"));
        int i = 0;
        do{
            JOptionPane.showMessageDialog(null, frase);
            i++;
        }while(i < vezes);
    }
}
