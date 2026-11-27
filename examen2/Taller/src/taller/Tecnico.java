/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller;

import java.util.concurrent.ThreadLocalRandom;

/**
 *
 * @author 2DAM
 */
public class Tecnico extends Thread{
    
    Taller taller;

    public Tecnico(Taller taller) {
        this.taller = taller;
    }

    @Override
    public void run() {
      try{
          System.out.println("Técnico espera la apertura del taller");
          taller.reparar();
          Thread.sleep(ThreadLocalRandom.current().nextInt(100, 400));
          taller.terminarReparacion();
          
      }catch(Exception e){
          System.out.println("error tecnico");
          System.out.println(e);
      }
    }
    
    
    
}
