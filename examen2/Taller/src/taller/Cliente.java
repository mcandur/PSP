/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller;

import java.util.Random;

/**
 *
 * @author 2DAM
 */
public class Cliente extends Thread{
    
    Taller taller;
    int id;
    Random random = new Random();

    public Cliente(Taller taller, int id) {
        this.taller = taller;
        this.id = id;
    }

    @Override
    public void run() {
        
        try{
            int tiempoEspera = random.nextInt(301);
            Thread.sleep(tiempoEspera);
            
            taller.depositarTlf(id);
            taller.esperarReparacion(id);
            
        }catch(Exception e){
            System.out.println("error cliente");
            System.out.println(e);
        }
       
        
        
        
    }
    
    
    
}
