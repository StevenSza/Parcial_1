/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import MedioNotificacion.Medio;
import MedioNotificacion.SMS;
import MedioNotificacion.Whatsapp;
import TipoNotificacion.Ofertas;
import TipoNotificacion.Saldo;
import TipoNotificacion.Tipo;

/**
 *
 * @author Estudiantes
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    /*Hechizo Oculus = new Oculusreparo();
    Hechizo Expec = new ExpectoPatronum();
 
    Hechizero hermione = new HermioneGranger();
    Hechizero ron = new RonWeasley();
    Hechizero harry = new HarryPotter();

    hermione.lanzarHechizo();
    ron.lanzarHechizo();
    harry.lanzarHechizo();
    
    harry.setHechizo(Oculus);
    harry.lanzarHechizo();
    
    hermione.setHechizo(Expec);
    hermione.lanzarHechizo();
    
    ron.lanzarHechizo();*/
    
    Tipo ofertas = new Ofertas();
    Medio SMS = new SMS();
    Medio whats = new Whatsapp();
    ofertas.nuevoMedio(SMS);
    ofertas.nuevoMedio(whats);
    ofertas.notificar();
    ofertas.eliminarMedio(whats);
    ofertas.notificar();
    
    Tipo saldo = new Saldo();
    Medio SMSSaldo = new SMS();
    Medio whatsSaldo = new Whatsapp();
    saldo.nuevoMedio(SMS);
    saldo.nuevoMedio(whats);
    saldo.notificar();
    }
    
}
