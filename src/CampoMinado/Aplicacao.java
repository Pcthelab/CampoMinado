package CampoMinado;
import CampoMinado.modelo.Tabuleiro;
import CampoMinado.visao.TabuleiroConsole;

public class Aplicacao {

    public static void main(String[] args) {

        Tabuleiro tabuleiro = new Tabuleiro(4,4,5);
        new TabuleiroConsole(tabuleiro);
    }
}
