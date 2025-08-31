/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import javax.swing.JOptionPane;
/**
 *
 * @author jhonn
 */
public class Estudiante extends Persona {
    
    private String carnet;
    
    public Estudiante (){
        
    }
    
    public Estudiante (String carnet,String nit,String nombres,String apellidos,String direccion,String telefono,String fecha_nacimiento,boolean genero){
        super (nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero);
        this.carnet = carnet;
        
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }
    
    
    
}
