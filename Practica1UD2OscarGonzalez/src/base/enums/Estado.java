package base.enums;

public enum Estado {
    PENDIENTE("Pendiente"),
    PAGADO("Pagado"),
    ENVIADO("Enviado"),
    CANCELADO("Cancelado");

    private String estadoEs;

    Estado(String estadoEs) {
        this.estadoEs = estadoEs;
    }

    public String getEstadoEs() {
        return estadoEs;
    }
}
