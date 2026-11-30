package siga;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade CRUD ===\n");

        AlunoDAO dao = new AlunoDAOMemoria();
        ServicoAluno servico = new ServicoAluno(dao);

        cadastrar(servico, new Aluno("Maria Silva", "2026001", 8.5));
        cadastrar(servico, new Aluno("Joao Souza",  "2026002", 6.0));

        List<Aluno> lista = servico.listar();
        lista.add(new Aluno("Intruso Silva", "9999999", 10));
        System.out.println("\nAlunos cadastrados (o intruso nao entrou):");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }

        try {
            servico.excluir("0000000");
        } catch (IllegalStateException e) {
            System.out.println("\nErro: " + e.getMessage());
        }

        cadastrar(servico, new Aluno("Media Absurda", "2026003", 50));
    }

    private static void cadastrar(ServicoAluno servico, Aluno aluno) {
        try {
            servico.cadastrar(aluno);
            System.out.println("Cadastrado: " + aluno);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Nao foi possivel cadastrar: " + e.getMessage());
        }
    }
}
