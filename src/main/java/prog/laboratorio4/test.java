/*
Requisitos:
Crear una clase base Empleado:
Atributos:
nombre
apellido
dni
email
codigoEmpleado
sueldoBasico
Métodos:
double calcularSueldo() (puede ser sobrescrito)
void mostrarInformacion()
Crear las siguientes subclases:
Gerente
Vendedor
Administrativo
Requisitos específicos:
Gerente:
Puede tener un bono adicional.
agregarEmpleado(ArrayList<Administrativo>, ArrayList<Vendedor>) que permita agregar empleados a la lista indicada.
Vendedor:
Tiene un atributo cantidadVentas.
Su salario depende de comisiones.
venderAuto(ArrayList<Auto> stock, ArrayList<Auto> vendidos) que quite el auto del stock
si existe y lo agregue a la lista de autos vendidos.
Administrativo:
Puede tener horas extra.
cargarAuto(ArrayList<Auto> stock) que agregue un auto a la lista de autos en stock.

En el main:
Crear 2 listas de autos:
ArrayList<Auto> autosStock para representar el stock de autos.
ArrayList<Auto> autosVendidos para representar los autos vendidos.
Crear un objeto Gerente gerente para agregar empleados.
Crear 2 listas de empleados:
ArrayList<Administrativo> administrativos para representar al personal administrativo.
ArrayList<Vendedor> vendedores para representar al personal de ventas.
Simular la carga de autos nuevos mediante un objeto Administrativo.
Simular la venta de autos mediante un objeto Vendedor.
Simular el avance de algunos autos.
Mostrar por consola los datos de los autos en stock y los autos vendidos.
Mostrar por consola los datos de los empleados.
 */

package prog.laboratorio4;

import java.util.ArrayList;
import prog.laboratorio4.vehiculos.Auto;

/**
 *
 * @author diego a. c.
 */
public class test {

    public static void main(String[] args) {
      
        
    ArrayList<Administrativo> administrativos = new ArrayList<>()  ;
    ArrayList<Vendedor> vendedores = new ArrayList<>() ;
    ArrayList<Auto> stock = new ArrayList<>();
    ArrayList<Auto> vendidos =  new ArrayList<>();
    Gerente gerente = new Gerente("Manuel", "Sanchez", 22002934, "gerencia@miempresa.com", 1 , 12000000);
    Administrativo admin1 = new Administrativo("Luisa" , "Ramirez" , 29405592 , "luisar@gmail.com" , 101 , 950000);
    Administrativo admin2 = new Administrativo("Carlos" , "Magallanes" , 27976534 , "magallanesc@hotmail.com" , 102 , 970000);
    Vendedor vend1 = new Vendedor("Mario" , "Venegas" , 28394548 , "mario28@gmail.com" , 103 , 250000,6,0.15);
    Vendedor vend2 = new Vendedor("Vero" , "Gutierres" , 30459931 , "verog@outlook.com" , 104 , 200000,5,0.18);
    
    administrativos.add(admin1);
    administrativos.add(admin2);
    vendedores.add(vend1);
    vendedores.add(vend2);
    
    administrativos.get(0).cargarAuto(stock);
    vendedores.get(0).venderAuto(stock, vendidos);
    administrativos.get(1).cargarAuto(stock);
    vendedores.get(1).venderAuto(stock, vendidos);
       
    System.out.println("-------------------------------");
        System.out.println("Autos moviendose");
    if(vendidos.size()>0){
        vendidos.get(0).mostrarInfo();
        vendidos.get(0).avanzar(10000);
        vendidos.get(0).mostrarInfo();   
    }
     if(stock.size()>0){
        stock.get(0).mostrarInfo();
        stock.get(0).avanzar(35000);
        stock.get(0).mostrarInfo();   
    }
     System.out.println("-------------------------------");
        System.out.println("Datos de empleados");
        for(Administrativo a : administrativos){
           a.mostrarInformacion();
       }
      for(Vendedor v : vendedores){
           v.mostrarInformacion();
       }
      
    }
  
}
