package siga;

import java.time.LocalDate;

public class AtestadoFrequencia {

    public String emitir(Aluno aluno) {
        if (!aluno.isRegular()) {
            throw new IllegalStateException(
                    "Aluno irregular: " + aluno.getMatricula());
        }

        StringBuilder documento = new StringBuilder();
        documento.append("FATEC DE PORTO FERREIRA\n");
        documento.append("Sistema de Gestao Academica\n---\n");
        documento.append("ATESTADO DE FREQUENCIA\n")
                 .append(aluno.getNome());
        documento.append("\n---\nEmitido em ").append(LocalDate.now());

        LogAcademico.registrar("ATESTADO", aluno);
        return documento.toString();
    }
}
