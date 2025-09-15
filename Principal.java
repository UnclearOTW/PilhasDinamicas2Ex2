package view;

import javax.swing.JOptionPane;
import controller.FatController;

public class Principal {
    public static void main(String[] args) {
        FatController fat = new FatController();
        try {
            int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número de 0 a 10:"));
            int resultado = fat.fatorial(n);
            JOptionPane.showMessageDialog(null, n + "! = " + resultado);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
