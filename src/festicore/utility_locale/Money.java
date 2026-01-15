package festicore.utility_locale;

import java.math.BigDecimal; //for real double numbers
import java.util.Currency;

public class Money {
    private BigDecimal amount;
    private Currency currency;

    public Money(BigDecimal amount) {
        this.amount = amount;
        this.currency = Currency.getInstance("EUR"); // default -> EUR
    }

    public Money(BigDecimal amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public Money(){}

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", amount, currency.getSymbol());
    }

    // Méthode pour multiplier le prix (ex: +20% => x1.2)
    public Money multiply(BigDecimal factor) {
        BigDecimal newAmount = this.amount.multiply(factor);
        return new Money(newAmount, this.currency); // <--- ON CRÉE UN NOUVEAU BILLET
    }

    public Money multiply(double factor) {
        return multiply(BigDecimal.valueOf(factor));
    }

    // Méthode pour ajouter un montant fixe
    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Unable to add different currencies");
        }
        BigDecimal newAmount = this.amount.add(other.amount);
        return new Money(newAmount, this.currency); // <--- ENCORE UN NOUVEAU
    }
}