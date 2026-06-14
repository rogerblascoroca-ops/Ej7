import java.util.ArrayList;

public class Partido {
    private String equipoLocal;
    private String equipoVisitante;
    private int golesLocal;
    private int golesVisitante;
    private ArrayList<Observador> observadores;

    public Partido(String equipoLocal, String equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        observadores = new ArrayList<>();
    }

    public void suscribir(Observador observador) {
        observadores.add(observador);
    }

    public void eliminar(Observador observador) {
        observadores.remove(observador);
    }

    public void notificar(String mensaje) {
        for (int i = 0; i < observadores.size(); i++) {
            observadores.get(i).actualizar(mensaje);
        }
    }

    public void iniciarPartido() {
        notificar("Empieza el partido");
    }

    public void descanso() {
        notificar("Descanso");
    }

    public void segundaParte() {
        notificar("Empieza la segunda parte");
    }

    public void golLocal() {
        golesLocal++;
        notificar("Gol " + equipoLocal + ". " + golesLocal + "-" + golesVisitante);
    }

    public void golVisitante() {
        golesVisitante++;
        notificar("Gol " + equipoVisitante + ". " + golesLocal + "-" + golesVisitante);
    }

    public void finalizar() {
        notificar("Final del partido");
    }
}
