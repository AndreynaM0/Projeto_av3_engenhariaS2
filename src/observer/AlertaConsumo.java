package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limite;
    private boolean acima;
    public AlertaConsumo(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
        this.acima = casa.consumoWatts() > limite;
    }
    public void dispositivoMudou(Dispositivo dispositivo) {
        boolean agoraAcima = casa.consumoWatts() > limite;
        if (agoraAcima && !acima) {
            System.out.println("Alerta: consumo acima de " + (int) limite + " W!");
        }
        acima = agoraAcima;
    }
}
