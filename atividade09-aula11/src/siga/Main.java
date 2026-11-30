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

        System.out.println("2) Estrutura curricular percorrida com instanceof");
        Modulo curso = new Modulo("DSM - Desenvolvimento de Software Multiplataforma");

        Modulo primeiro = new Modulo("1o semestre");
        primeiro.adicionar(new Disciplina("Algoritmos", 80));
        primeiro.adicionar(new Disciplina("Banco de Dados I", 60));

        Modulo segundo = new Modulo("2o semestre");
        segundo.adicionar(new Disciplina("Tecnicas de Programacao II", 80));
        segundo.adicionar(new Disciplina("Desenvolvimento Web II", 80));

        curso.adicionar(primeiro);
        curso.adicionar(segundo);
        curso.adicionar(new Disciplina("Projeto Integrador", 40));

        GradeCurricular grade = new GradeCurricular();
        grade.imprimir(curso, 1);
        System.out.println("   Carga total: " + grade.calcularCarga(curso) + "h");
        System.out.println("   >> DESLIZE 3: a travessia com instanceof aparece DUAS vezes,");
        System.out.println("      uma em calcularCarga e outra em imprimir. Uma terceira");
        System.out.println("      operacao exigiria uma terceira copia.");

        System.out.println();
        System.out.println("Sua tarefa: ver o README.md e a ficha de atividade pratica.");
    }

    private static void mostrar(String titulo, Relatorio relatorio) {
        System.out.println("   --- " + titulo + " ---");
        for (String linha : relatorio.gerar().split("\n")) {
            System.out.println("   " + linha);
        }
    }
}
