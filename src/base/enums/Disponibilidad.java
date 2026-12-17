package base.enums;

public enum Disponibilidad {
    STOCK("En stock"),
    AGOTADO("Agotado"),
    RESERVA("Reserva"),
    PROXIMAMENTE("Próximamente");

    private String valor;

    Disponibilidad(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
