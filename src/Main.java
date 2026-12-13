import composite.ArCondicionado;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;
import command.AjustarTemperaturaComando;
import command.Comando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static void consumo(int passo, Grupo casa) {
        System.out.println("Passo " + passo + ": consumo total = " + (int) casa.consumoWatts() + " W");
    }

    public static void main(String[] args) {
        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo superior = new Grupo("Andar superior");
        Grupo quarto = new Grupo("Quarto");
        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado ar = new ArCondicionado("Ar do quarto");

        casa.adicionar(terreo);
        casa.adicionar(superior);
        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        superior.adicionar(quarto);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(ar);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000);
        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        List<Comando> comandos = new ArrayList<Comando>();
        comandos.add(new DesligarComando(terreo));
        comandos.add(new DesligarComando(lampadaQuarto));
        comandos.add(new AjustarTemperaturaComando(ar, 22));
        comandos.add(new LigarComando(ar));
        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, new MacroComando("Boa noite", comandos));
        controle.definirBotao(3, new AjustarTemperaturaComando(ar, 18));

        System.out.println("Árvore inicial:");
        casa.exibir(0);
        consumo(1, casa);
        controle.pressionar(0);
        consumo(2, casa);
        controle.pressionar(1);
        consumo(3, casa);
        controle.pressionar(2);
        consumo(4, casa);
        controle.desfazer();
        consumo(5, casa);
        controle.refazer();
        consumo(6, casa);
        controle.pressionar(3);
        consumo(7, casa);
        controle.desfazer();
        consumo(8, casa);
        controle.desfazer();
        consumo(9, casa);
        controle.desfazer();
        controle.desfazer();
        consumo(10, casa);
        controle.desfazer();
        consumo(11, casa);
        log.imprimir();
    }
}
