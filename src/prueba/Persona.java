/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba;

import java.util.ArrayList;

/**
 *
 * @author USER
 */
public abstract class Persona {
   ArrayList nombre;
   ArrayList apellido;
   ArrayList cedula;
   ArrayList telefono;
   ArrayList edad;
  

    public Persona(ArrayList nombre, ArrayList apellido, ArrayList cedula, ArrayList telefono, ArrayList edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.telefono = telefono;
        this.edad = edad;
    }

    public ArrayList getNombre() {
        return nombre;
    }

    public void setNombre(ArrayList nombre) {
        this.nombre = nombre;
    }
     
    public ArrayList getApellido() {
        return apellido;
    }

    public void setApellido(ArrayList apellido) {
        this.apellido = apellido;
    }
    
     public ArrayList getCedula() {
        return cedula;
    }

    public void setCedula(ArrayList cedula) {
        this.cedula = cedula;
    }
    public ArrayList getTelefono() {
        return telefono;
    }

    public void setTelefono(ArrayList telefono) {
        this.telefono = telefono;
    }
    

    public ArrayList getEdad() {
        return edad;
    }

    public void setEdad(ArrayList edad) {
        this.edad = edad;
    }
  
  
   public abstract void GuardarNombre(String nombre);
   public abstract void GuardarApellido(String apellido);
   public abstract void GuardarCedula(int cedula);
   public abstract void GuardarTelefono(int telefono);
   public abstract void GuardarEdad(int edad);
   
   public abstract void ConectarNombre(String nombre);
   public abstract void ConectarApellido(String apellido);
   public abstract void ConectarCedula(int cedula);
   public abstract void ConectarTelefono(int telefono);
   public abstract void ConectarEdad(int edad);
   
   
   
  
   
  
    
}
