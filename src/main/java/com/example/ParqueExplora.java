package com.example;

public class ParqueExplora implements EspacioCultural {

    public String getNombre() {
        return "Parque Explora";
    }

    public void mostrarHorario() {
        System.out.println("Horario: 8:30 AM - 5:30 PM");
    }

    public String obtenerRequisitoEntrada() {
        return "Boleta pagada";
    }

    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Interactuando con experimentos científicos...");
    }
}