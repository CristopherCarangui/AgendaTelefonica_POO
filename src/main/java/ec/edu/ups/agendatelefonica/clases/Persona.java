/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.agendatelefonica.clases;
import java.util.Date;
/**
 *
 * @author USER
 */
public class Persona {
    private String cedula ;
    private String nombre ;
    private Date fechaNacimiento;
    
    public Persona(){
        
    }

    public Persona(String cedula, String nombre, Date fechaNacimiento) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }
    
   
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int calcularEdad(Date fechaActual){
        return fechaActual.getYear()-fechaNacimiento.getYear();
    }

    @Override
    public String toString() {
        String resultado = "Datos del usuario: \n";
        resultado += "Numero de cedula: " + cedula + "\n";
        resultado += "Nombre del Titular: " + nombre + "\n";
        resultado += "Fecha de Nacimiento: " + fechaNacimiento;
        
        return resultado;  
    }
    
    
}
