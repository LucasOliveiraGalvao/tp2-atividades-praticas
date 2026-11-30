package siga;

public class RelatorioComCabecalho extends RelatorioDeAlunos {

    @Override
    public String gerar() {
        return "FATEC DE PORTO FERREIRA\n"
             + "Sistema de Gestao Academica\n"
             + "---\n"
             + super.gerar();
    }
}
