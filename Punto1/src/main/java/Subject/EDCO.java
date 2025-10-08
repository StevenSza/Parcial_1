/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subject;

import java.util.ArrayList;
import java.util.List;
import Observer.Estudiante;

/**
 *
 * @author Estudiantes
 */
public class EDCO implements UniversidadCentral {
    
  public List<Estudiante> estudiantes = new ArrayList<Estudiante>();
  private String nombreCurso;
  private String Modalidad;
  private int numeroEstudiantes;
    
  public EDCO(){
      this.estudiantes = new ArrayList<>();
  }
    

    
    
    @Override
    public void subscribe(Estudiante est) {
        estudiantes.add(est);
    }

    @Override
    public void unSubscribe(Estudiante est) {
        estudiantes.remove(est);
    }
    
     @Override
    public void notify(String nombreCurso, String Modalidad, int numeroEstudiantes) {
        for (Estudiante estudiante : estudiantes){
        estudiante.upDate(nombreCurso, Modalidad, numeroEstudiantes);    }
    }
    

    public void setCurso(String nombreCurso, String Modalidad, int numeroEstudiantes) {
        this.nombreCurso = nombreCurso;
        this.Modalidad = Modalidad;
        this.numeroEstudiantes = numeroEstudiantes;
        notify(nombreCurso, Modalidad, numeroEstudiantes);
    }

   
    
    
    
}
