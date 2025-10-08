/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subject;

import Observer.Estudiante;

/**
 *
 * @author Estudiantes
 */
public interface UniversidadCentral {
    
    public void subscribe(Estudiante estudiante);
        
    public void unSubscribe(Estudiante estudiante);
        
    public void notify(String nombreCurso ,String Modalidad,int numeroEstudiantes);
}
