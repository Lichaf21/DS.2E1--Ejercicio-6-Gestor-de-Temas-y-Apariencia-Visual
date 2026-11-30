public final class PanelProductividad {
    private final GestorTemas temas;
    public PanelProductividad(GestorTemas temas) { this.temas = temas; }
    public String describirApariencia() {
        return "Panel: tema " + temas.consultarTema() + ", colores " + temas.obtenerColores();
    }
}
