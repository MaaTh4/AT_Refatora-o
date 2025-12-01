package org.example.ex3;

public class PriceCalculator {

    public double calculatePrice(double basePrice, CustomerType customerType, boolean holiday) {
        double discount = calcularDescontoBase(customerType);
        discount += calcularDescontoFeriado(holiday);

        return aplicarDesconto(basePrice, discount);
    }

    private double calcularDescontoBase(CustomerType customerType) {
        return switch (customerType) {
            case REGULAR -> 0.10;
            case PREMIUM -> 0.15;
            default -> 0.0;
        };
    }

    private double calcularDescontoFeriado(boolean holiday) {
        return holiday ? 0.05 : 0.0;
    }

    private double aplicarDesconto(double basePrice, double discount) {
        return basePrice * (1 - discount);
    }
}

