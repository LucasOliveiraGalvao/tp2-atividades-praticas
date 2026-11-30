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

        Professor p1 = new Professor();
        p1.nome = "Ana Pereira";
        p1.siape = "SP12345";
        p1.ativo = true;
        System.out.println("Professor: " + p1.nome + " (SIAPE " + p1.siape + ")");
    }

    private static void imprimirAluno(Aluno aluno) {
        System.out.println("Aluno: " + aluno.getNome()
                + " | Matricula: " + aluno.getMatricula()
                + " | Media: " + aluno.getMedia()
                + " | Ativo: " + (aluno.isAtivo() ? "sim" : "nao"));
    }
}
