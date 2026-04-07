package com.example;

public class JardinBotanico implements EspacioCultural {

    public String getNombre() {
        return "Jardín Botánico";
    }

    public void mostrarHorario() {
        System.out.println("Horario: 9:00 AM - 4:30 PM");
    }

    public String obtenerRequisitoEntrada() {
        return "Entrada libre (algunos eventos requieren registro)";
    }

    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Caminando por el Bosque Tropical...");
    }
}