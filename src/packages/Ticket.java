package packages;

import java.time.Duration;
import java.time.LocalDateTime;

// ticket
public class Ticket {
    private String matricula;
    private int zona;
    private LocalDateTime inicio;
    private LocalDateTime fin;   // auto asignado

    // Constructor: recibe matricula, zona, inicio, duracion (minutos)
    public Ticket(String matricula, int zona, LocalDateTime inicio, int duracion) {
        this.zona = zona;
        this.fin = inicio.plusMinutes(duracion);  // calculamos fin aquí
        this.matricula = matricula;
        this.inicio = inicio;
    }

    // --- Getters y setters (el enunciado los pide) ---
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getZona() {
        return zona;
    }

    public void setZona(int zona) {
        this.zona = zona;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    public void setFin(LocalDateTime fin) {
        this.fin = fin;
    }

    // Método getDuracion(): calcula minutos entre inicio y fin
    public double getDuracion() {
        Duration d = Duration.between(inicio, fin);
        return d.toMinutes();
    }

    // Método vencido(): true si la hora actual es posterior a fin
    public boolean vencido() {
        return LocalDateTime.now().isAfter(fin);
    }

    // toString() para mostrar la info del ticket
    @Override
    public String toString() {
        return "Ticket{" +
                "matricula='" + matricula + '\'' +
                ", zona=" + zona +
                ", inicio=" + inicio +
                ", fin=" + fin +
                '}';
    }
}
