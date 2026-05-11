/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jsandwich;

/**
 *
 * @author MOYAHABO
 */
import javax.swing.*;

public class JSandwich {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sublime Sandwich Shop");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setContentPane(new NewJPanel());

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
