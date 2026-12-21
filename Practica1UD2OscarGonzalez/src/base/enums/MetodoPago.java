package base.enums;

public enum MetodoPago {
    EFECTIVO("Efectivo"),
    TARJETA("Tarjeta"),
    TRANSFERENCIA("Transferencia");

    private String metodoPagoEs;

    MetodoPago(String metodoPagoEs) {
        this.metodoPagoEs = metodoPagoEs;
    }

    public String getMetodoPagoEs() {
        return metodoPagoEs;
    }
}
