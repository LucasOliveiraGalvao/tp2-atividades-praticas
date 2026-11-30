package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Aula 11: Decorator e Composite ===");
        System.out.println();
        System.out.println("1) Relatorios montados com decoradores");

        Relatorio oficial = new ComCabecalho(new ComNumeracao(new RelatorioDeAlunos()));
        mostrar("Oficial (cabecalho + numeracao)", oficial);

        Relatorio rascunho = new ComMarcaDagua(new ComNumeracao(new RelatorioDeAlunos()));
        mostrar("Rascunho (numeracao + marca d'agua)", rascunho);

        Relatorio completo = new ComMarcaDagua(new ComCabecalho(new ComNumeracao(new RelatorioDeAlunos())));
        mostrar("Completo (os tres)", completo);
        System.out.println();

        System.out.println("2) Estrutura curricular com Composite");
        Modulo curso = new Modulo("DSM - Desenvolvimento de Software Multiplataforma");

        Modulo primeiro = new Modulo("1o semestre");
        primeiro.adicionar(new Disciplina("Algoritmos", 80));
        primeiro.adicionar(new Disciplina("Banco de Dados I", 60));

        Modulo segundo = new Modulo("2o semestre");
        segundo.adicionar(new Disciplina("Tecnicas de Programacao II", 80));
        segundo.adicionar(new Disciplina("Desenvolvimento Web II", 80));

        Modulo optativas = new Modulo("Optativas");
        optativas.adicionar(new Disciplina("Ingles Tecnico", 40));
        segundo.adicionar(optativas);

        curso.adicionar(primeiro);
        curso.adicionar(segundo);
        curso.adicionar(new Disciplina("Projeto Integrador", 40));

        mostrarGrade(curso);
    }

    private static void mostrarGrade(ItemCurricular item) {
        item.imprimir(1);
        System.out.println("   Carga total: " + item.getCargaHoraria() + "h");
    }

    private static void mostrar(String titulo, Relatorio relatorio) {
        System.out.println("   --- " + titulo + " ---");
        for (String linha : relatorio.gerar().split("\n")) {
            System.out.println("   " + linha);
        }
    }
}
