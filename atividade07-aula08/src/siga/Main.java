package siga;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade CRUD ===\n");

        ServicoAluno servico = new ServicoAluno(new AlunoDAOMemoria());

        cadastrar(servico, new Aluno("Maria Silva", "2026001", 8.5));
        cadastrar(servico, new Aluno("Joao Souza", "2026002", 6.0));
        cadastrar(servico, new Aluno("Maria Repetida", "2026001", 7.0));
        cadastrar(servico, new Aluno("Media Absurda", "2026003", 50));

        listar(servico);
        consultar(servico, "2026002");
        consultar(servico, "1234567");

        List<Aluno> lista = servico.listar();
        lista.add(new Aluno("Intruso Silva", "9999999", 10));

        alterar(servico, new Aluno("Maria Silva", "2026001", 9.0));
        alterar(servico, new Aluno("Ninguem", "5555555", 5.0));

        excluir(servico, "2026002");
        excluir(servico, "0000000");

        listar(servico);
    }

    private static void cadastrar(ServicoAluno servico, Aluno aluno) {
        try {
            servico.cadastrar(aluno);
            System.out.println("Cadastrado com sucesso: " + aluno);
        } catch (IllegalArgumentException e) {
            System.out.println("Dados invalidos ao cadastrar " + aluno.getNome() + ": " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Nao foi possivel cadastrar " + aluno.getNome() + ": " + e.getMessage());
        }
    }

    private static void consultar(ServicoAluno servico, String matricula) {
        try {
            System.out.println("Consulta: " + servico.consultar(matricula));
        } catch (IllegalStateException e) {
            System.out.println("Consulta falhou: " + e.getMessage());
        }
    }

    private static void alterar(ServicoAluno servico, Aluno aluno) {
        try {
            servico.alterar(aluno);
            System.out.println("Alterado com sucesso: " + aluno);
        } catch (IllegalArgumentException e) {
            System.out.println("Dados invalidos ao alterar: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Nao foi possivel alterar: " + e.getMessage());
        }
    }

    private static void excluir(ServicoAluno servico, String matricula) {
        try {
            servico.excluir(matricula);
            System.out.println("Excluido com sucesso: " + matricula);
        } catch (IllegalStateException e) {
            System.out.println("Nao foi possivel excluir: " + e.getMessage());
        }
    }

    private static void listar(ServicoAluno servico) {
        System.out.println("\nAlunos cadastrados:");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }
        System.out.println();
    }
}
