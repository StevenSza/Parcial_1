/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipoNotificacion;

import MedioNotificacion.Whatsapp;

/**
 *
 * @author Estudiantes
 */
public class Saldo extends Tipo{
    public Saldo(){
        super(new Whatsapp() , "Se le notificara cuando su saldo sea menor al escogido");
    }
}
