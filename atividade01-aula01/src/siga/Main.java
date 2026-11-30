package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Sistema de Gestão Acadêmica Simplificado ===");
        System.out.println("Versão INICIAL (a ser refatorada na Aula 1)\n");

        Aluno a1 = new Aluno();
        a1.nome = "Maria Silva";
        a1.matricula = "2026001";
        a1.media = 8.5;
        a1.ativo = true;

        Aluno a2 = new Aluno();
        a2.nome = "João Souza";
        a2.matricula = "2026002";
        a2.media = -5;
        a2.ativo = true;

        a1.media = 15;

        imprimirAluno(a1);
        imprimirAluno(a2);

        Professor p1 = new Professor();
        p1.nome = "Ana Pereira";
        p1.siape = "SP12345";
        p1.ativo = true;
        System.out.println("Professor: " + p1.nome + " (SIAPE " + p1.siape + ")");

        System.out.println("\nObserve que o programa aceitou médias inválidas (-5 e 15).");
        System.out.println("Sua tarefa na Aula 1 é refatorar este código para impedir isso.");
    }

    private static void imprimirAluno(Aluno aluno) {
        System.out.println("Aluno: " + aluno.nome
                + " | Matrícula: " + aluno.matricula
                + " | Média: " + aluno.media
                + " | Ativo: " + (aluno.ativo ? "sim" : "não"));
    }
}
