package siga;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private String codigo;
    private Professor professor;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma(String codigo, Professor professor) {
        this.codigo = codigo;
        this.professor = professor;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public String getCodigo() {
        return codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public List<Aluno> getAlunos() {
        return new ArrayList<>(alunos);
    }

    public double calcularMediaDaTurma() {
        if (alunos.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (Aluno aluno : alunos) {
            soma += aluno.getMedia();
        }
        return soma / alunos.size();
    }
}
