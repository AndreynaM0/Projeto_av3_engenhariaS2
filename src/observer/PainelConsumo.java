package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class PainelConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    public PainelConsumo(ElementoCasa casa) { this.casa = casa; }
    public void dispositivoMudou(Dispositivo dispositivo) {
        System.out.println("Painel: consumo total = " + (int) casa.consumoWatts() + " W");
    }
}
