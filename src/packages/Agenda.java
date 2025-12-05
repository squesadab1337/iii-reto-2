package packages;

import java.util.ArrayList;
import java.util.List;

// agenda
public class Agenda {

    private List<Ticket> lista;

    // Constructor: inicializa la lista
    public Agenda() {
        this.lista = new ArrayList<>();
    }

    // public Agenda add(Ticket t)
    public Agenda add(Ticket t) {
        lista.add(t);
        return this;    // permite encadenar llamadas si quieres
    }

    // public Agenda filtrarVencidos(int zona_)
    public Agenda filtrarVencidos(int zona_) {
        Agenda resultado = new Agenda();

        for (Ticket t : lista) {
            if (t.getZona() == zona_ && t.vencido()) {
                resultado.add(t);
            }
        }

        return resultado;
    }

    // public Agenda filtrarActivos(int zona_)
    public Agenda filtrarActivos(int zona_) {
        Agenda resultado = new Agenda();

        for (Ticket t : lista) {
            if (t.getZona() == zona_ && !t.vencido()) {
                resultado.add(t);
            }
        }

        return resultado;
    }

    // public String toString()
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Ticket t : lista) {
            sb.append(t.toString())
              .append(System.lineSeparator());
        }

        return sb.toString();
    }

    // (opcional) para pruebas, por si quieres acceder a la lista
    public List<Ticket> getLista() {
        return lista;
    }
}
