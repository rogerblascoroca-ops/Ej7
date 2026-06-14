public class Estadisticas implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("Estadisticas: " + mensaje);
    }
}
