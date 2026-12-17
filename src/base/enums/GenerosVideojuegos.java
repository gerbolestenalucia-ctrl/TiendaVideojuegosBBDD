package base.enums;

public enum GenerosVideojuegos {
    ACCION("Acción"),
    AVENTURA("Aventura"),
    RPG("Rol"),
    DEPORTES("Deportes"),
    CARRERAS("Carreras"),
    ESTRATEGIA("Estrategia"),
    SIMULACION("Simulación"),
    TERROR("Terror"),
    PUZZLE("Puzzle");

    private String valor;

    GenerosVideojuegos(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
