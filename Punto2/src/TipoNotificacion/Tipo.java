/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipoNotificacion;

import MedioNotificacion.Medio;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Estudiantes
 */
public abstract class Tipo {
    public List<Medio> medios = new ArrayList<Medio>();
    Medio medio;
    String Nombre;
    public Tipo () {};

    public Tipo(Medio medio, String Nombre) {
        this.medio = medio;
        this.Nombre = Nombre;
    }
    
   public void nuevoMedio(Medio newmedio){
       medios.add(newmedio);
   }
   public void eliminarMedio(Medio newMedio){
       newMedio.noNotificar();
       medios.remove(newMedio);
   } 
   
    public void notificar(){
        System.out.println(Nombre); 
        for (Medio medio : medios){
        medio.notificar();
        }
    
}
    
}
