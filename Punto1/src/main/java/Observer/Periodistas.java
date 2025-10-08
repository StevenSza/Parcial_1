/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author Estudiantes
 */
public class Periodistas implements Estudiante{
 
    public String nombrePeriodista;

    public Periodistas(String s) {
        this.nombrePeriodista = s;
    }
    
    public Periodistas() {
    }
    


    @Override
    public void upDate(String nombreCurso, String Modalidad, int numeroEstudiantes) {
                System.out.println("Desde la EDCO se le informa a "+ nombrePeriodista +" del grupo de periodismo de la Universidad Central de Oriente que se "
                        + "ha creado un nuevo curso con las siguientes caracterizticas:\n"
                + "Nombre del curso: "+ nombreCurso+"\n"
                + "Modalidad: "+Modalidad +"\n"
                + "Numero de cupos disponibles: "+numeroEstudiantes+"\n"+"\n");   
    }
    
    
    
    
   
}
