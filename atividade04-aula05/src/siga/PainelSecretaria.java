package siga;

public class PainelSecretaria implements Painel {

    @Override
    public void montar() {
        System.out.println("=== Painel da Secretaria ===");
        System.out.println("- Matriculas");
        System.out.println("- Emissao de documentos");
        System.out.println("- Cadastro de alunos");
    }
}
