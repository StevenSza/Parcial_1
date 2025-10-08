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
public class Ofertas extends Tipo{
    public Ofertas(){
        super(new Whatsapp() , "Promociones y Ofertas");
    }
    
}
