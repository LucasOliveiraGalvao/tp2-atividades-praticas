package siga;

public abstract class DecoradorRelatorio implements Relatorio {

    protected final Relatorio relatorio;

    public DecoradorRelatorio(Relatorio relatorio) {
        this.relatorio = relatorio;
    }
}
