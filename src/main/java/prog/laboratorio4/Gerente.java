/*



 */
package prog.laboratorio4;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Gerente extends Empleados{

    private double bonoadicional;
   

    public Gerente(String nombre, String apellido, int dni, String email, int codigoempleado, double sueldobasico) {
        super(nombre, apellido, dni, email, codigoempleado, sueldobasico);
    }
      
    
    public void agregarEmpleado(ArrayList<Administrativo> admin, ArrayList<Vendedor> vend){
       Scanner datos = new Scanner(System.in);
       Scanner numeros = new Scanner(System.in);
       String nombre , apellido , email , dato, ingreso;
       int dni , codigoempleado;
       double sueldobasico;
       do{
        System.out.println("Desea Agregar un empleado Administrativo? (S/n)");
          ingreso = datos.next();
         } while(!ingreso.equals("s")|| !ingreso.equals("S")|| !ingreso.equals("n")|| !ingreso.equals("s"));
        if(ingreso.equals("s")|| ingreso.equals("S")){
        
            System.out.println("Ingrese nombre del Administrativo: ");
            nombre = datos.nextLine();
            System.out.println("Ingrese apellido del Administrativo: ");
            apellido = datos.nextLine();
            System.out.println("Ingrese email del Administrativo: ");
            email = datos.next();
            System.out.println("Ingrese dni del Administrativo: ");
            dni = numeros.nextInt();
            System.out.println("Ingrese codigo de empleado del Administrativo: ");
            codigoempleado = numeros.nextInt();
            System.out.println("Ingrese Sueldo del Administrativo: ");
            sueldobasico = numeros.nextInt();
            admin.add(new Administrativo(nombre , apellido,dni , email, codigoempleado,sueldobasico));
            System.out.println("Se agrego un Administrativo..");
            }
         do{
        System.out.println("Desea Agregar un empleado Vendedor? (S/n)");
          ingreso = datos.next();
          } while(!ingreso.equals("s")|| !ingreso.equals("S")|| !ingreso.equals("n")|| !ingreso.equals("s"));
        if(ingreso.equals("s")|| ingreso.equals("S")){
        
            System.out.println("Ingrese nombre del Vendedor: ");
            nombre = datos.nextLine();
            System.out.println("Ingrese apellido del Vendedor : ");
            apellido = datos.nextLine();
            System.out.println("Ingrese email del Vendedor: ");
            email = datos.next();
            System.out.println("Ingrese dni del Vendedor: ");
            dni = numeros.nextInt();
            System.out.println("Ingrese codigo de empleado del Vendedor: ");
            codigoempleado = numeros.nextInt();
            System.out.println("Ingrese Sueldo del Vendedor: ");
            sueldobasico = numeros.nextInt();
            vend.add(new Vendedor(nombre , apellido , dni , email , codigoempleado, sueldobasico));
            System.out.println("Se agrego un vendedor ..");
            }
    }

    public void setBonoadicional(double bonoadicional) {
        this.bonoadicional = bonoadicional;
    }
    
}
