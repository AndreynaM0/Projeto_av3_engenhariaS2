package observer;

import composite.Dispositivo;
import java.util.ArrayList;
import java.util.List;

public class LogEventos implements ObservadorCasa {
    private final List<String> eventos = new ArrayList<String>();
    public void dispositivoMudou(Dispositivo dispositivo) {
        eventos.add(dispositivo.nome() + (dispositivo.estaLigado() ? ": ligado" : ": desligado"));
    }
    public void imprimir() {
        System.out.println("\nLog de eventos:");
        for (String evento : eventos) { System.out.println(evento); }
    }
}
