package base.enums;

public enum Tipo {
    ACCESORIO("Accesorio"),
    CAMARA("Cámara"),
    ILUMINACION("Iluminación"),
    OBJETIVO("Objetivo");

    private String tipoEs;

    Tipo(String tipoEs) {
        this.tipoEs = tipoEs;
    }

    public String getTipoEs() {
        return tipoEs;
    }

}
