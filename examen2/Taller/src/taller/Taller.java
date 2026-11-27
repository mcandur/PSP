/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller;

/**
 *
 * @author 2DAM
 */
public class Taller {
    
    boolean primeraVez = true;
    int tlfActual = 0;
    int lugarOcupado = 0;
    
    //estanteria
    int[] estanteria = new int[3];
    int espacioOcupado = 0;
    
    boolean[] acabado = new boolean[13];
    
    public synchronized void depositarTlf(int id) throws InterruptedException{
        while(espacioOcupado == 3){
            System.out.println("Cliente " + id + " espera: estantería llena.");
            wait();
        }
        
        if(espacioOcupado == 0){
            estanteria[0] =  id;
            espacioOcupado ++;
             System.out.println("Cliente " + id + " deposita el movil 1/3.");
             notifyAll();
        } else if (espacioOcupado < 3){
            if(estanteria[1] == 0){
                estanteria[1] = id;
                espacioOcupado++;
                System.out.println("Cliente " + id + " deposita el movil 2/3.");
                wait();
            }else if (estanteria[2] == 0){
                estanteria[2] = id;
                espacioOcupado++;
                System.out.println("Cliente " + id + " deposita el movil 3/3.");
                wait();
            }
        }
        
        
   
    }
    
    public synchronized void reparar () throws InterruptedException{
        if (primeraVez){
            if (espacioOcupado<3){
                wait();
            }
            primeraVez = false;
        }
        
        tlfActual = estanteria[0];
        for (int i = 0; i < 12; i++) {
            estanteria[i] = estanteria[i+1];
        }
        espacioOcupado--;
        notifyAll();
        
        System.out.println("Técnico retira el movil " + tlfActual + " Estanteria " + espacioOcupado + "/3");
      
    }

    public synchronized void terminarReparacion(){
        System.out.println("Tenico  termina de reparar el movil " + tlfActual);
        acabado[tlfActual]=true;

        notifyAll();
    }
    
    public synchronized void esperarReparacion(int id) throws InterruptedException{
        while(!this.acabado[id-1]){
            wait();
        }
        System.out.println("Cliente " + id+ " recoge su movil reparado y se marcha.");
    }
    
    
}
