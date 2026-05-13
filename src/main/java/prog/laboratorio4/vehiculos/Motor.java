/*

 */
package prog.laboratorio4.vehiculos;

/**
 *
 * @author DAC
 */
public class Motor {
    
  private int kilometrosRecorridos= 0;
  private double cilindrada; 
  private int caballosFuerza; 
  private int frecuenciacambioaceite = 100000;  
  
 public Motor(){
     
 } 

    public Motor(int kilometrosRecorridos, double cilindrada, int caballosFuerza) {
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.cilindrada = cilindrada;
        this.caballosFuerza = caballosFuerza;
    }
 
 public boolean requiereCambioAceite(int kms){
  
      return kilometrosRecorridos +kms >frecuenciacambioaceite ;    
 }

    public int getFrecuenciacambioaceite() {
        return frecuenciacambioaceite;
    }

    public void setFrecuenciacambioaceite(int frecuenciacambioaceite) {
        this.frecuenciacambioaceite = frecuenciacambioaceite;
    }

 
 
    public int getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void setKilometrosRecorridos(int kilometrosRecorridos) {
        this.kilometrosRecorridos = kilometrosRecorridos;
       
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(float cilindrada) {
        this.cilindrada = cilindrada;
    }

    public int getCaballosFuerza() {
        return caballosFuerza;
    }

    public void setCaballosFuerza(int caballosFuerza) {
        this.caballosFuerza = caballosFuerza;
    }
 
 
}
