public class Main {
    public static void main(String[] args) {
        GestorTemas temas = GestorTemas.getInstancia();
        PanelProductividad panelTareas = new PanelProductividad(temas);
        PanelProductividad panelCalendario = new PanelProductividad(GestorTemas.getInstancia());
        System.out.println(panelTareas.describirApariencia());
        temas.cambiarTema(TemaVisual.OSCURO);
        System.out.println("Cambio aplicado: " + panelTareas.describirApariencia());
        System.out.println("Otra vista actualizada: " + panelCalendario.describirApariencia());
    }
}
