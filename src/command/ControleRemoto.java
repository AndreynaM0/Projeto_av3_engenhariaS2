package command;

import java.util.Stack;

public class ControleRemoto {
    private final Comando[] botoes = new Comando[6];
    private final Stack<Comando> executados = new Stack<Comando>();
    private final Stack<Comando> desfeitos = new Stack<Comando>();

    private boolean valido(int numero) {
        if (numero < 0 || numero >= botoes.length) {
            System.out.println("Botão inválido: " + numero);
            return false;
        }
        return true;
    }
    public void definirBotao(int numero, Comando comando) {
        if (valido(numero)) { botoes[numero] = comando; }
    }
    public void pressionar(int numero) {
        if (!valido(numero)) { return; }
        Comando comando = botoes[numero];
        if (comando == null) {
            System.out.println("Botão " + numero + " vazio.");
            return;
        }
        System.out.println("Executar: " + comando.descricao());
        comando.executar();
        executados.push(comando);
        desfeitos.clear();
    }
    public void desfazer() {
        if (executados.empty()) {
            System.out.println("Não há nada para desfazer.");
            return;
        }
        Comando comando = executados.pop();
        System.out.println("Desfazer: " + comando.descricao());
        comando.desfazer();
        desfeitos.push(comando);
    }
    public void refazer() {
        if (desfeitos.empty()) {
            System.out.println("Não há nada para refazer.");
            return;
        }
        Comando comando = desfeitos.pop();
        System.out.println("Refazer: " + comando.descricao());
        comando.executar();
        executados.push(comando);
    }
}
