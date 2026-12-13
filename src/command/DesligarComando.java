package command;

import composite.Dispositivo;
import composite.ElementoCasa;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DesligarComando implements Comando {
    private final ElementoCasa elemento;
    private final Stack<List<Dispositivo>> dispositivosSalvos = new Stack<List<Dispositivo>>();
    private final Stack<List<Boolean>> estadosSalvos = new Stack<List<Boolean>>();
    public DesligarComando(ElementoCasa elemento) { this.elemento = elemento; }
    public void executar() {
        List<Dispositivo> dispositivos = elemento.obterDispositivos();
        List<Boolean> estados = new ArrayList<Boolean>();
        for (Dispositivo dispositivo : dispositivos) { estados.add(dispositivo.estaLigado()); }
        dispositivosSalvos.push(dispositivos);
        estadosSalvos.push(estados);
        elemento.desligar();
    }
    public void desfazer() {
        List<Dispositivo> dispositivos = dispositivosSalvos.pop();
        List<Boolean> estados = estadosSalvos.pop();
        for (int i = 0; i < dispositivos.size(); i++) {
            if (estados.get(i)) { dispositivos.get(i).ligar(); }
            else { dispositivos.get(i).desligar(); }
        }
    }
    public String descricao() { return "Desligar " + elemento.nome(); }
}
