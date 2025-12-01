package org.example.ex2;

public enum InvoiceType {
    SIMPLE("Simples"),
    WITH_TAX("Com imposto"),
    GHOST("Fantasma"),
    UNKNOWN("Desconhecido");

    private final String descricao;

    InvoiceType(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static InvoiceType fromCode(int code) {
        return switch (code) {
            case 1 -> SIMPLE;
            case 2 -> WITH_TAX;
            case -1 -> GHOST;
            default -> UNKNOWN;
        };
    }
}
