package siga;

public class ConsultaBuilder {

    private String tabela;
    private String filtro;
    private String ordenacao;
    private int limite;
    private int offset;
    private int timeoutSegundos = 30;
    private boolean somenteAtivos;

    public ConsultaBuilder(String tabela) {
        this.tabela = tabela;
    }

    public ConsultaBuilder filtro(String filtro) {
        this.filtro = filtro;
        return this;
    }

    public ConsultaBuilder ordenarPor(String ordenacao) {
        this.ordenacao = ordenacao;
        return this;
    }

    public ConsultaBuilder limite(int limite) {
        this.limite = limite;
        return this;
    }

    public ConsultaBuilder offset(int offset) {
        this.offset = offset;
        return this;
    }

    public ConsultaBuilder timeout(int segundos) {
        this.timeoutSegundos = segundos;
        return this;
    }

    public ConsultaBuilder somenteAtivos() {
        this.somenteAtivos = true;
        return this;
    }

    public Consulta construir() {
        StringBuilder sb = new StringBuilder("SELECT * FROM ").append(tabela);
        if (filtro != null) {
            sb.append(" WHERE ").append(filtro);
        }
        if (somenteAtivos) {
            sb.append(filtro != null ? " AND ativo = 1" : " WHERE ativo = 1");
        }
        if (ordenacao != null) {
            sb.append(" ORDER BY ").append(ordenacao);
        }
        if (limite > 0) {
            sb.append(" LIMIT ").append(limite);
        }
        if (offset > 0) {
            sb.append(" OFFSET ").append(offset);
        }
        return new Consulta(sb.toString(), timeoutSegundos);
    }
}
