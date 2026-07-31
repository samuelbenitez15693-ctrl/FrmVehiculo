/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasepoo;

/**
 *
 * @author samuel
 */
public class ClasePOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         //llamada de formulario
    FrmVehiculo ventana = new FrmVehiculo();
    ventana.setVisible(true);
        
        // TODO code application logic here
    Vehiculo carro1= new Vehiculo("Toyota", "Corolla", 2025 );
    //carro1.marca = "Toyota";
   // carro1.modelo = "Corolla";
   // carro1.anio = 2025;
   // carro1.precio = 185000;
    carro1.setPrecio(185000);
    
    Vehiculo carro2 = new Vehiculo("Jeep","Wrangler TJ", 2021 );
   // carro2.marca = "Jeep";
   // carro2.modelo = "Wrangler TJ";
   // carro2.anio = 2001;
  //carro2.precio = 75000;
    carro2.setPrecio(75000);
    
    
    //para mostar informacion
    carro1.mostrarInformacion();
     System.out.println("----------------");
    carro2.mostrarInformacion();
    }
    
   
}
