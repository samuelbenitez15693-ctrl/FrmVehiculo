/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepoo;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
/**
 *
 * @author samuel
 */
public class FrmVehiculo extends JFrame {
    
    //Labels
    JLabel lblTitulo = new JLabel("REGISTRO DE VEHICULO");
    JLabel lblMarca = new JLabel("Marca:");
    JTextField txtMarca = new JTextField();
    JLabel lblModelo = new JLabel("Modelo:");
    JTextField txtModelo = new JTextField();
    JLabel lblAnio = new JLabel("Año:");
    JTextField txtAnio = new JTextField();
    JLabel lblPrecio = new JLabel("Precio: ");
    JTextField txtPrecio = new JTextField();
    JButton btnGuardar = new JButton("Guardar");   
    
    //constructor
    public FrmVehiculo (){
        setTitle("Registro de Vehiculo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo (null);
        setLayout(null);
        
        lblTitulo.setBounds(150,20,200,30);
        add(lblTitulo);
        lblMarca.setBounds(50,70,100,30);
        add(lblMarca);
        txtMarca.setBounds(150,70,200,30);
        add(txtMarca);
        lblModelo.setBounds(50,110,100,30);
        add(lblModelo);
        txtModelo.setBounds(150,110,200,30);
        add(txtModelo);
        lblAnio.setBounds(50,150,100,30);
        add(lblAnio);
        txtAnio.setBounds(150,150,200,30);
        add(txtAnio);
        lblPrecio.setBounds(50, 190, 100, 30);
        add(lblPrecio);
        txtPrecio.setBounds(150,190,200,30);
        add(txtPrecio);   
        btnGuardar.setBounds(150,250,120,35);
        add(btnGuardar);   
        
    }
    
}
