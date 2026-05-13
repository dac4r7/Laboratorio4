# Laboratorio4

## Requisitos:
# Crear una clase base Empleado:

Atributos:
```
nombre
apellido
dni
email
codigoEmpleado
sueldoBasico
```
Métodos:
```
double calcularSueldo() (puede ser sobrescrito)
void mostrarInformacion()
```
# Crear las siguientes subclases:
* Gerente
* Vendedor
* Administrativo

# Requisitos específicos:
Gerente:

* Puede tener un bono adicional.
* agregarEmpleado(ArrayList<Administrativo>, ArrayList<Vendedor>) que permita agregar empleados a la lista indicada.

Vendedor:

* Tiene un atributo cantidadVentas.
* Su salario depende de comisiones.
*venderAuto(ArrayList<Auto> stock, ArrayList<Auto> vendidos) que quite el auto del stock si existe y lo agregue a la lista de autos vendidos.

Administrativo:

* Puede tener horas extra.
* cargarAuto(ArrayList<Auto> stock) que agregue un auto a la lista de autos en stock.

# En el main:
Crear 2 listas de autos:
```
ArrayList<Auto> autosStock para representar el stock de autos.
ArrayList<Auto> autosVendidos para representar los autos vendidos.
Crear un objeto Gerente gerente para agregar empleados.
```

Crear 2 listas de empleados:
```
ArrayList<Administrativo> administrativos para representar al personal administrativo.
ArrayList<Vendedor> vendedores para representar al personal de ventas.
```
* Simular la carga de autos nuevos mediante un objeto Administrativo.
* Simular la venta de autos mediante un objeto Vendedor.
* Simular el avance de algunos autos.
* Mostrar por consola los datos de los autos en stock y los autos vendidos.
* Mostrar por consola los datos de los empleados.

