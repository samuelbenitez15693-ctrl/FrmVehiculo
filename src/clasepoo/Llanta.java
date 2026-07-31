/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepoo;

/**
 *
 * @author samuel
 */
public class Llanta {
    private String marca;
    private int tamanio;
    private double presion;
    
    //Constructor
 public Llanta (String marca, int tamanio){
     this.marca = marca;
     this.tamanio = tamanio;
 }
 
 //metodo para mostrar informacion
 public void mostarInformacion() {
     System.out.println("Maraca de llanta: " + marca);
     System.out.println("Tamaño: " + tamanio + "Pulgadas");
     System.out.println("Presion: "+ presion + "PSI");
 }
}
