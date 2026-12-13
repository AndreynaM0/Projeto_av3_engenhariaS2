package composite;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorCasa;


public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potencia;
    private boolean ligado;
    private final List<ObservadorCasa> observadores = new ArrayList<ObservadorCasa>();

    protected Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
    }

    public String nome() { return nome; }
    public boolean estaLigado() { return ligado; }
    public double consumoWatts() { return ligado ? potencia : 0; }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            notificar();
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            notificar();
        }
    }

    public void inscrever(ObservadorCasa observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void cancelar(ObservadorCasa observador) { observadores.remove(observador); }
    public void inscreverEmTodos(ObservadorCasa observador) { inscrever(observador); }

    private void notificar() {
        for (ObservadorCasa observador : observadores) {
            observador.dispositivoMudou(this);
        }
    }

    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) { System.out.print("  "); }
        System.out.println(nome + (ligado ? " [ligado]" : " [desligado]"));
    }

    public List<Dispositivo> obterDispositivos() {
        List<Dispositivo> dispositivos = new ArrayList<Dispositivo>();
        dispositivos.add(this);
        return dispositivos;
    }
}
