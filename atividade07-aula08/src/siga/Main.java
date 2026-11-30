package siga;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade CRUD e Etapa 1 (código inicial) ===\n");

        AlunoDAO dao = new AlunoDAOMemoria();
        ServicoAluno servico = new ServicoAluno(dao);

        cadastrar(servico, new Aluno("Maria Silva", "2026001", 8.5));
        cadastrar(servico, new Aluno("João Souza",  "2026002", 6.0));
        System.out.println();

        System.out.println("Alunos cadastrados:");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }

        List<Aluno> lista = servico.listar();
        lista.add(new Aluno("Intruso Silva", "9999999", 10));
        System.out.println("\nApós a tela inserir um aluno DIRETAMENTE na lista:");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }
        System.out.println("  (o 'Intruso' entrou sem passar pelo serviço)");

        dao.remover("0000000");
        System.out.println("\nExclusão de matrícula inexistente: 'removido com sucesso'");
        System.out.println("  (mas nada foi removido — falha silenciosa)");

        Aluno suspeito = new Aluno("Média Absurda", "2026003", 50);
        if (suspeito.getMedia() >= 0 && suspeito.getMedia() <= 100) {
            System.out.println("\nA tela aprovou média 50 (limite 0..100),");
            try {
                servico.cadastrar(suspeito);
            } catch (IllegalArgumentException e) {
                System.out.println("  mas o serviço recusou: " + e.getMessage());
                System.out.println("  (a mesma regra mora em dois lugares, com limites diferentes)");
            }
        }

        System.out.println();
        try {
            dao.atualizar(new Aluno("Maria Silva", "2026001", 9.0));
        } catch (UnsupportedOperationException e) {
            System.out.println("Atualizar: " + e.getMessage());
        }

        System.out.println("\nSua tarefa: completar o CRUD, implementar a camada de serviço");
        System.out.println("e corrigir os três deslizes (coleção exposta, exclusão silenciosa");
        System.out.println("e validação duplicada). Depois, consolide a Etapa 1 no repositório.");
    }

    
    private static void cadastrar(ServicoAluno servico, Aluno aluno) {
        try {
            servico.cadastrar(aluno);
            System.out.println("Cadastrado: " + aluno);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Não foi possível cadastrar: " + e.getMessage());
        }
    }
}
