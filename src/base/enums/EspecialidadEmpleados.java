package base.enums;

public enum EspecialidadEmpleados {
    TATUADOR("Tatuador"),
    ANILLADOR("Piercer"),
    DISENADOR("Diseñador"),
    RECEPCIONISTA("Recepcionista");

    private String valor;

    EspecialidadEmpleados(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
