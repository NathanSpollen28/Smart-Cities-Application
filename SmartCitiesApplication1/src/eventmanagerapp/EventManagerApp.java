/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eventmanagerapp;

import javax.swing.SwingUtilities;
/**
 *
 * @author Oran King
 */
public class EventManagerApp {

  
    public static void main(String[] args) {
        // TODO code application logic here
        SwingUtilities.invokeLater(() -> {
            new EventGUI().setVisible(true);
        });
    }
    
}
