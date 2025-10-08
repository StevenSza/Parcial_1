/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Observer.CommunityManagers;
import Observer.Periodistas;
import Observer.WebMaster;
import Subject.EDCO;

/**
 *
 * @author Estudiantes
 */
public class Main {
    
    public static void main(String[] args) {
        /*Periodistas barista = new Periodistas();
        EDCO productor = new EDCO();
        Periodistas barista1 = new Periodistas("Jose Gonzales");
        Periodistas barista2 = new Periodistas("Juana Arco");
        Periodistas barista3 = new Periodistas("Jacinto Rojas");
        
        productor.subscribe(barista1);
        productor.subscribe(barista2);
        
        productor.setProduction("Geisha", "Frutos Rojos", "Colombia-Huila", 150, "HuilaCoffe", 500);
        productor.unSubscribe(barista2);
        productor.setProduction("Tabi", "Chocolate", "Colombia-Huila", 180, "HuilaCoffe", 1000);*/
        
        Periodistas periodista = new Periodistas("Manuela Saenz");
        WebMaster webMaster = new WebMaster("Daniela Corcho");
        Periodistas periodista1 = new Periodistas("Antonio Sanchez");
        CommunityManagers comuManagers = new CommunityManagers("Wendy Sanpablo");
        
        EDCO edco = new EDCO();
        
        edco.subscribe(periodista);
        edco.subscribe(webMaster);
        
        ///////////////////////////////////////////////////////////////////////
        
        edco.setCurso("Fundamentos de Inteligencia Artificial","Virtual", 32);
        edco.unSubscribe(periodista);
        edco.setCurso("Domotica Avanzada","Presencial", 28);
        edco.subscribe(periodista1);
        edco.subscribe(comuManagers);
        edco.setCurso("Pedagogia Decolonial","Presencial / Asistidas por TIC", 35);
        edco.unSubscribe(periodista1);
        edco.unSubscribe(comuManagers);
        edco.unSubscribe(webMaster);
        edco.setCurso("****","********", 689);
        
    }
}
