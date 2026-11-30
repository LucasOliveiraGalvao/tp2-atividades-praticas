package siga;

import java.time.LocalDate;

public abstract class DocumentoAcademico {

    public final String emitir(Aluno aluno) {
        verificarSituacao(aluno);
        StringBuilder documento = new StringBuilder();
        documento.append(cabecalho());
        documento.append(corpo(aluno));
        documento.append(rodape());
        if (precisaAssinatura()) {
            documento.append("\nAssinado digitalmente pela secretaria academica.");
        }
        LogAcademico.registrar(tipo(), aluno);
        return documento.toString();
    }

    private void verificarSituacao(Aluno aluno) {
        if (!aluno.isRegular()) {
            throw new IllegalStateException("Aluno irregular: " + aluno.getMatricula());
        }
    }

    private String cabecalho() {
        return "FATEC DE PORTO FERREIRA\nSistema de Gestao Academica\n---\n";
    }

    private String rodape() {
        return "\n---\nEmitido em " + LocalDate.now();
    }

    protected abstract String tipo();

    protected abstract String corpo(Aluno aluno);

    protected boolean precisaAssinatura() {
        return true;
    }
}
