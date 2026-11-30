package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade Factory ===\n");

        CriadorPainel[] criadores = {
            new CriadorPainelAluno(),
            new CriadorPainelProfessor(),
            new CriadorPainelCoordenador(),
            new CriadorPainelSecretaria()
        };

        for (CriadorPainel criador : criadores) {
            criador.abrirPainel();
            System.out.println();
        }
    }
}
