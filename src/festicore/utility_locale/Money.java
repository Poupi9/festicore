package festicore.utility_locale;

import java.math.BigDecimal;
import festicore.enums.Currency;
import java.math.RoundingMode;

public class Money {
    private BigDecimal amount;
    private Currency currency;

    public Money(BigDecimal amount) {
        this.amount = amount;
        this.currency = Currency.EUR;
    }

    public Money(BigDecimal amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public Money() {}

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

    public Money multiply(BigDecimal factor) {
        BigDecimal newAmount = this.amount.multiply(factor);
        return new Money(newAmount, this.currency);
    }

    public Money multiply(double factor) {
        return multiply(BigDecimal.valueOf(factor));
    }

    public Money add(Money other) {
        if (this.currency != other.currency) {
            throw new IllegalArgumentException("Impossible to add different moneys");
        }
        BigDecimal newAmount = this.amount.add(other.amount);
        return new Money(newAmount, this.currency);
    }
}