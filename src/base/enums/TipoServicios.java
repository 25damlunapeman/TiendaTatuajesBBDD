package base.enums;

public enum TipoServicios {
    TATUAJE("Tatuaje"),
    RETOQUE("Retoque"),
    COVER_UP("Cover Up"),
    PIERCING("Piercing"),
    ELIMINACION_LASER("Eliminación Láser");

    private String valor;

    TipoServicios(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

}
