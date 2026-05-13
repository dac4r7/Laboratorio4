/*
 
 */
package prog.laboratorio4;

import java.util.ArrayList;
import java.util.Scanner;
import prog.laboratorio4.vehiculos.Auto;

/**
 *
 * @author diego
 */
public class Vendedor extends Empleados{

    private int cantidaddeventas;
    private double comisiones;
    
    public Vendedor(String nombre, String apellido, int dni, String email, int codigoempleado, 
                     double sueldobasico,int cantidaddeventas, double comisiones) {
       super(nombre, apellido, dni, email, codigoempleado, sueldobasico);
        this.cantidaddeventas = cantidaddeventas;
        this.comisiones = comisiones;
        
    }

    public Vendedor(String nombre, String apellido, int dni, String email, int codigoempleado, double sueldobasico) {
        super(nombre, apellido, dni, email, codigoempleado, sueldobasico);
    }
    

    public int getCantidaddeventas() {
        return cantidaddeventas;
    }

    public void setCantidaddeventas(int cantidaddeventas) {
        this.cantidaddeventas = cantidaddeventas;
    }

    public double getComisiones() {
        return comisiones;
    }

    public void setComisiones(double comisiones) {
        this.comisiones = comisiones;
    }
    
    
    public double getSueldo(){
        return getCantidaddeventas()*getComisiones();
    }
    
    public void venderAuto(ArrayList<Auto> stock, ArrayList<Auto> vendidos){
        Scanner datos = new Scanner(System.in);
        Scanner numero = new Scanner(System.in);
        String ingreso,aux ;
        int num;
         do{
        System.out.println("Desea Vender un auto? (S/n)");
          ingreso = datos.next();
          } while(!ingreso.equals("s")&& !ingreso.equals("S")&& !ingreso.equals("n")&& !ingreso.equals("s"));
        if(ingreso.equals("s")|| ingreso.equals("S")){
            
            System.out.println("Lista de Autos Disponibles");
            verLista(stock);
            System.out.print("Ingrese el numero de Vehiculo a vender -> ");
            num = Integer.parseInt(numero.nextLine());
           
            if(num > stock.size() || num < 0){
                System.out.println("No hay autos en Stock o no existe el vehiculo");
             }else { 
                vendidos.add(stock.get(num));
                aux = stock.get(num).getMarca();
                stock.remove(num);
                System.out.println("VEHICULO " + aux+ " VENDIDO\n");
                System.out.println("Lista actualizada de stock");
                verLista(stock);
                System.out.println("Lista actualizada de Vendidos");
                verLista(vendidos);
                }       
            }
    }
    
    public void verLista(ArrayList<Auto> listaautos){
        for(Auto auto : listaautos){
                System.out.println("Vehiculo nro : "+ listaautos.indexOf(auto)+ auto.mostrarInfo() );         
            }
        
    }
}
