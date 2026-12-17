package base.enums;

public enum Plataformas {
    PC("PC"),
    PS5("PlayStation 5"),
    XBOX("Xbox Series X/S"),
    NINTENDOSWITCH("Nintendo Switch");

    private String valor;

    Plataformas(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}