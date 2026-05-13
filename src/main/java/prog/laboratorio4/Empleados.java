/*
 
 */
package prog.laboratorio4;

/**
 *
 * @author diego
 */
public abstract class Empleados {
 private String  nombre;
 private String apellido;
 private int dni;
 private String email;
 private int codigoempleado;
 private double sueldobasico; 
 
 Empleados(String nombre , String apellido , int dni , String email , int codigoempleado , double sueldobasico){
     this.nombre = nombre;
     this.apellido = apellido;
     this.dni = dni ;
     this.email = email;
     this.codigoempleado = codigoempleado;
     this.sueldobasico = sueldobasico;
 }
 
 public double calcularSueldo(){
    return getSueldobasico(); 
 }
 
void mostrarInformacion(){
    System.out.println("\n-----------DATOS DEL EMPLEADO-------------"+
              "\nNombre : " + getNombre() + "\n" + "Apellido : "+ getApellido()+
              "\nDni : " + getDni() + "\n" + "Email : "+ getEmail()+
               "\nCodigo Empleado : " + getCodigoempleado() + "\nSueldo basico: USD "+
           getSueldobasico()+"\n------------------------------------------------------" );   
}

    public double getSueldobasico() {
        return sueldobasico;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getDni() {
        return dni;
    }

    public String getEmail() {
        return email;
    }

    public int getCodigoempleado() {
        return codigoempleado;
    }

}
