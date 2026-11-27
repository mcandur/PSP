/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller;

/**
 *
 * @author 2DAM
 */
public class main {
    public static void main(String[] args) throws InterruptedException {
        Taller t = new Taller();
        Tecnico tecnico = new Tecnico(t);
        tecnico.start();
        
        for (int i = 0; i < 13; i++) {
            Cliente c = new Cliente(t, i);
            c.start();
            c.join();
        }
        
        
        
    }
    
}
