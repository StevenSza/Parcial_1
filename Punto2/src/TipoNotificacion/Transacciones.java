/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipoNotificacion;

/**
 *
 * @author Estudiantes
 */
public class Transacciones extends Tipo{
    public Transacciones(){
        super(new MedioNotificacion.Whatsapp() , "Se le notificara las trasacciones realizadas");
    }
}
