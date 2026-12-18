package base.enums;

public enum MetodoPago {
    TARJETA("Tarjeta"),
    EFECTIVO("Efectivo"),
    BIZUM("Bizum");

    private String valor;

    MetodoPago(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
