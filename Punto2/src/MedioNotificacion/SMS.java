/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MedioNotificacion;

/**
 *
 * @author Estudiantes
 */
public class SMS implements Medio{

    @Override
    public void notificar() {
        System.out.println("\n Se le notificara via SMS");
        }

    @Override
    public void noNotificar() {
    System.out.println("\n No se le notificara via SMS");    }
    }