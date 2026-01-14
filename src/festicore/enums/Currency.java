package festicore.enums;

public enum Currency {

    EUR(1.0, "€"),
    USD(1.10, "$"),
    GBP(0.85, "£"),
    JPY(162.0, "¥"),
    INR(91.0, "₹"),
    CNY(7.90, "¥"),
    BRL(5.50, "R$"),
    CAD(1.48, "$");

    private final double rate;
    private final String symbol;

    Currency(double rate, String symbol) {
        this.rate = rate;
        this.symbol = symbol;
    }

    public double getRate() { return rate; }
    public String getSymbol() { return symbol; }
}
