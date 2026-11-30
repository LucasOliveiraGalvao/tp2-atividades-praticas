package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Sistema de Gestao Academica Simplificado ===");
        System.out.println("Versao refatorada (Aula 1)\n");

        Aluno a1 = new Aluno("Maria Silva", "2026001", 8.5);
        imprimirAluno(a1);

        try {
            Aluno a2 = new Aluno("Joao Souza", "2026002", -5);
            imprimirAluno(a2);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar aluno: " + e.getMessage());
        }

        try {
            a1.setMedia(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao mudar media: " + e.getMessage());
        }
        imprimirAluno(a1);

        Professor p1 = new Professor("Ana Pereira", "SP12345");
        System.out.println("Professor: " + p1.getNome() + " (SIAPE " + p1.getSiape() + ")");

        Turma turma = new Turma("DSM-2A", p1);
        turma.adicionarAluno(a1);
        turma.adicionarAluno(new Aluno("Carlos Almeida", "2026003", 7.0));
        System.out.println();
        System.out.println("Turma " + turma.getCodigo() + " - professora " + turma.getProfessor().getNome());
        for (Aluno aluno : turma.getAlunos()) {
            imprimirAluno(aluno);
        }
        System.out.println("Media da turma: " + turma.calcularMediaDaTurma());
    }

    private static void imprimirAluno(Aluno aluno) {
        System.out.println("Aluno: " + aluno.getNome()
                + " | Matricula: " + aluno.getMatricula()
                + " | Media: " + aluno.getMedia()
                + " | Ativo: " + (aluno.isAtivo() ? "sim" : "nao"));
    }
}
