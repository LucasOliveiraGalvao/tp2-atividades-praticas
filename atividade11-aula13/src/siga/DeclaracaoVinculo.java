package siga;

public class DeclaracaoVinculo extends DocumentoAcademico {

    @Override
    protected String tipo() {
        return "DECLARACAO";
    }

    @Override
    protected String corpo(Aluno aluno) {
        return "DECLARACAO DE VINCULO\nDeclaramos que " + aluno.getNome()
                + " possui vinculo ativo com esta instituicao.";
    }
}
