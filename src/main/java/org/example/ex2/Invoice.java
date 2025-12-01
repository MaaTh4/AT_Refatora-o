package org.example.ex2;

public class Invoice {

    private String clientName;
    private String clientEmail;
    private double amount;
    private InvoiceType type;

    public Invoice(String clientName, String clientEmail, double amount, InvoiceType type) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.amount = amount;
        this.type = type;
    }

    // Getters e setters
    public String getClientName() {
        return clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public double getAmount() {
        return amount;
    }

    public InvoiceType getType() {
        return type;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public void process() {

        if (!emailValido(clientEmail)) {
            System.out.println("Email inválido. Falha no envio.");
        }

        System.out.println(descricaoCabecalhoTipo());

        // Imprimir nota no console
        System.out.println(gerarConteudoNota());
        System.out.println("---------------------");

        // Enviar nota por email
        System.out.println("Enviando nota fiscal para: " + clientEmail);
        enviarPorEmail(clientEmail, gerarConteudoNota());
    }

    private boolean emailValido(String email) {
        if (email == null) {
            return false;
        }
        return email.contains("@");
    }

    private String descricaoCabecalhoTipo() {
        return switch (type) {
            case SIMPLE -> "Nota fiscal simples";
            case WITH_TAX -> "Nota fiscal com imposto";
            case GHOST -> "Nota fiscal fantasma";
            case UNKNOWN -> "Tipo desconhecido";
        };
    }

    private String gerarConteudoNota() {
        return """
                --- NOTA FISCAL ---
                Cliente: %s
                Valor: R$ %.2f
                Tipo: %s
                """.formatted(clientName, amount, type.getDescricao());
    }

    public void enviarPorEmail(String email, String conteudo) {
        //Simular envio para o email
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }
}
