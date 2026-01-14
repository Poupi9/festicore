package festicore.utility_locale;

import festicore.enums.Currency;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatService {

    // format date dd mmmm yyyy
    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd MMMM yyyy 'à' HH:mm", Locale.FRENCH);

    //convert and format the new price
    public String formatPrice(double amountInEuro, Currency currency) {
        double convertedAmount = amountInEuro * currency.getRate();

        return String.format("%.2f %s", convertedAmount, currency.getSymbol());
    }

    public String formatDate(LocalDateTime date) {
        return date.format(dateFormatter);
    }
}
