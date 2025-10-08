/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MedioNotificacion;

/**
 *
 * @author Estudiantes
 */
public class Whatsapp implements Medio{

    @Override
    public void notificar() {
        System.out.println("\n Se le notificara via Whatsapp");
        }

    @Override
    public void noNotificar() {
        System.out.println("\n No se le notificara via Whatsapp");
    }
    
}
