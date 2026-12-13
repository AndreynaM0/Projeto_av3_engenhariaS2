package command;

import composite.ArCondicionado;
import java.util.Stack;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final int temperatura;
    private final Stack<Integer> anteriores = new Stack<Integer>();
    public AjustarTemperaturaComando(ArCondicionado ar, int temperatura) {
        this.ar = ar;
        this.temperatura = temperatura;
    }
    public void executar() {
        anteriores.push(ar.getTemperatura());
        ar.setTemperatura(temperatura);
    }
    public void desfazer() { ar.setTemperatura(anteriores.pop()); }
    public String descricao() { return "Ajustar " + ar.nome() + " para " + temperatura + " °C"; }
}
