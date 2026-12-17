package base.enums;

public enum EstiloTatuajes {
    TRADICIONAL("Tradicional"),
    NEOTRADICIONAL("Neotradicional"),
    REALISMO("Realismo"),
    ACUARELA("Acuarela"),
    MINIMALISTA("Minimalista"),
    GEOMETRICO("Geométrico"),
    BLACKWORK("Blackwork"),
    JAPONES("Japonés"),
    TRIBAL("Tribal"),
    DOTWORK("Dotwork"),
    OLD_SCHOOL("Old School"),
    NEW_SCHOOL("New School");

    private String valor;

    EstiloTatuajes(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

}
