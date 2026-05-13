/*




 */
package prog.laboratorio4;

import java.util.ArrayList;
import java.util.Scanner;
import prog.laboratorio4.vehiculos.Auto;
import prog.laboratorio4.vehiculos.Motor;

/**
 *
 * @author diego
 */
public class Administrativo extends Empleados{

    public int horasextra;
    
    public Administrativo(String nombre, String apellido, int dni, String email, int codigoempleado, double sueldobasico) {
        super(nombre, apellido, dni, email, codigoempleado, sueldobasico);
        
    }

  public void cargarAuto(ArrayList<Auto> stock){

    Scanner datos = new Scanner(System.in);
        Scanner numero = new Scanner(System.in);
        String ingreso ,marca , modelo, color ;
        int num,kilometros,caballosfuerza;
        double precio,cilindrada;
        Motor motor;
        
         do{
        System.out.println("Desea Ingresar un auto? (S/n)");
          ingreso = datos.next();
      
          } while(!ingreso.equals("s")&& !ingreso.equals("S")&& !ingreso.equals("n")&& !ingreso.equals("N"));
        if(ingreso.equals("s")|| ingreso.equals("S")){
            
            System.out.println("Ingrese datos del Vehiculo");
            System.out.println("Datos del Motor");
             System.out.print("\nKilometros :");
             kilometros = Integer.parseInt(numero.nextLine());
             System.out.print("\nCilindrada :");
             cilindrada = Double.parseDouble(numero.nextLine());
             System.out.print("\nPotencia(HP) :" );
             caballosfuerza = Integer.parseInt(numero.nextLine());
            System.out.println("Datos del Auto");
             System.out.print("\nMarca :");
             datos.nextLine();
             marca = datos.nextLine();
             System.out.print("\nModelo :");
             modelo = datos.nextLine();
             System.out.print("\nColor :" );
             color = datos.nextLine();
            System.out.print("\nPrecio :");
            precio = Integer.parseInt(datos.nextLine());
            
            stock.add( new Auto(marca, modelo , color , new Motor(kilometros, cilindrada,caballosfuerza) ,precio));
            System.out.println("Lista de Autos");        
            verLista(stock);
               
            }      
  }
  
   public void verLista(ArrayList<Auto> listaautos){
        for(Auto auto : listaautos){
                System.out.println("Vehiculo nro : "+ listaautos.indexOf(auto)+"\n" + auto.mostrarInfo() );         
            }

   }
}
