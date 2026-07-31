/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepoo;

/**
 *
 * @author samuel
 */
public class Vehiculo {
   String marca;
   String modelo;
   int anio;
   double precio;
   private Llanta llanta;
   
   //Constuctor
  public Vehiculo(String marca, String modelo, int anio){
     this.marca = marca;
    this.modelo = modelo;
    this.anio = anio;
    this.llanta = llanta;
 
}
  //Validacion de precio
  
  public void setPrecio(double precio) {
      if (precio > 0){
      this.precio = precio;
  }else{
    System.out.println("Error: el precio debe ser mayor que cero");
}
 }
  
 //metodo para mostrar informacion
 public void mostrarInformacion(){
    System.out.println("Marca: "+ marca);
    System.out.println("Modelo. "+ modelo); 
    System.out.println("Año: "+ anio);
    System.out.println("Precio: Q"+ precio);
 }
}
