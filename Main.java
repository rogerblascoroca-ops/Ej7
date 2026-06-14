public class Main {
    public static void main(String[] args) {
        Partido partido = new Partido("Barcelona", "Madrid");

        Usuario usuario1 = new Usuario("Carlos");
        Usuario usuario2 = new Usuario("Ana");
        Usuario usuario3 = new Usuario("Luis");

        Estadisticas estadisticas = new Estadisticas();

        partido.suscribir(usuario1);
        partido.suscribir(usuario2);
        partido.suscribir(usuario3);
        partido.suscribir(estadisticas);

        partido.iniciarPartido();
        partido.golLocal();
        partido.descanso();

        partido.eliminar(usuario3);

        partido.segundaParte();
        partido.golVisitante();
        partido.finalizar();
    }
}
