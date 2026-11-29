import java.util.Map;

public final class GestorTemas {
    private TemaVisual tema = TemaVisual.CLARO;
    private GestorTemas() { }
    private static class Holder { private static final GestorTemas INSTANCIA = new GestorTemas(); }
    public static GestorTemas getInstancia() { return Holder.INSTANCIA; }

    public synchronized void cambiarTema(TemaVisual nuevoTema) {
        if (nuevoTema == null) throw new IllegalArgumentException("El tema es obligatorio");
        tema = nuevoTema;
    }
    public synchronized TemaVisual consultarTema() { return tema; }
    public synchronized Map<String, String> obtenerColores() {
        if (tema == TemaVisual.CLARO)
            return Map.of("fondo", "#FFFFFF", "texto", "#202124", "acento", "#1967D2");
        return Map.of("fondo", "#202124", "texto", "#F1F3F4", "acento", "#8AB4F8");
    }
}
