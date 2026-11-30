package siga;

public class Consulta {

    private String sql;
    private int timeoutSegundos;

    public Consulta(String sql, int timeoutSegundos) {
        this.sql = sql;
        this.timeoutSegundos = timeoutSegundos;
    }

    public String getSql() {
        return sql;
    }

    public int getTimeoutSegundos() {
        return timeoutSegundos;
    }
}
