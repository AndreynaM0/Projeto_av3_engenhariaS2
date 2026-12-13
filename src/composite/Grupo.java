package composite;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorCasa;


public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<ElementoCasa>();

    public Grupo(String nome) { this.nome = nome; }
    public String nome() { return nome; }
    public void adicionar(ElementoCasa elemento) {
        if (elemento == this) { throw new IllegalArgumentException("Um grupo não pode conter a si mesmo."); }
        filhos.add(elemento);
    }
    public void remover(ElementoCasa elemento) { filhos.remove(elemento); }
    public void ligar() { for (ElementoCasa filho : filhos) { filho.ligar(); } }
    public void desligar() { for (ElementoCasa filho : filhos) { filho.desligar(); } }
    public double consumoWatts() {
        double total = 0;
        for (ElementoCasa filho : filhos) { total += filho.consumoWatts(); }
        return total;
    }
    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) { System.out.print("  "); }
        double consumo = consumoWatts();
        String valor = consumo == (long) consumo ? Long.toString((long) consumo) : Double.toString(consumo);
        System.out.println(nome + " (" + valor + " W)");
        for (ElementoCasa filho : filhos) { filho.exibir(nivel + 1); }
    }
    public void inscreverEmTodos(ObservadorCasa observador) {
        for (ElementoCasa filho : filhos) { filho.inscreverEmTodos(observador); }
    }
    public List<Dispositivo> obterDispositivos() {
        List<Dispositivo> dispositivos = new ArrayList<Dispositivo>();
        for (ElementoCasa filho : filhos) { dispositivos.addAll(filho.obterDispositivos()); }
        return dispositivos;
    }
}
