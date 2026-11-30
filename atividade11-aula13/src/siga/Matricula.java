package siga;

public class Matricula {

    private final Aluno aluno;
    private final String codigoTurma;
    private String situacao = "PRE_MATRICULADA";

    public Matricula(Aluno aluno, String codigoTurma) {
        this.aluno = aluno;
        this.codigoTurma = codigoTurma;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    public String getSituacao() {
        return situacao;
    }

    public void confirmar() {
        if (situacao.equals("PRE_MATRICULADA")) {
            situacao = "CONFIRMADA";
        } else if (situacao.equals("TRANCADA")) {
            situacao = "CONFIRMADA";
        } else {
            throw new IllegalStateException(
                    "Nao e possivel confirmar uma matricula " + situacao);
        }
    }

    public void trancar() {
        if (situacao.equals("CONFIRMADA")) {
            situacao = "TRANCADA";
        } else {
            throw new IllegalStateException(
                    "Nao e possivel trancar uma matricula " + situacao);
        }
    }

    public void cancelar() {
        if (situacao.equals("PRE_MATRICULADA")
                || situacao.equals("CONFIRMADA")
                || situacao.equals("TRANCADA")) {
            situacao = "CANCELADA";
        } else {
            throw new IllegalStateException(
                    "Nao e possivel cancelar uma matricula " + situacao);
        }
    }
}
