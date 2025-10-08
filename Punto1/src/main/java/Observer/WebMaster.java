/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author Estudiantes
 */
public class WebMaster implements Estudiante{
 
    public String nombreWebMaster;

    public WebMaster(String s) {
        this.nombreWebMaster = s;
    }
    
    public WebMaster() {
    }
    


    @Override
    public void upDate(String nombreCurso, String Modalidad, int numeroEstudiantes) {
                System.out.println("Desde la EDCO se le informa a "+ nombreWebMaster +" del grupo de WebMaster de la Universidad Central de Oriente que se "
                        + "ha creado un nuevo curso con las siguientes caracterizticas:\n"
                + "Nombre del curso: "+ nombreCurso+"\n"
                + "Modalidad: "+Modalidad +"\n"
                + "Numero de cupos disponibles: "+numeroEstudiantes+"\n"+"\n");   
    }
    
}
