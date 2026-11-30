package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade Factory ===\n");

        GerenciadorLogin login = new GerenciadorLogin();

        login.montarPainel("ALUNO");
        System.out.println();
        login.montarPainel("PROFESSOR");
        System.out.println();
        login.montarPainel("COORDENADOR");
    }
}
