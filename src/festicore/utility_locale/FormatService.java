package festicore.utility_locale;

import festicore.enums.Currency;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatService {

    public String formatDate(LocalDateTime date) {
        // hours from system
        Locale currentLocale = Locale.getDefault();

        // pattern is defined according to the language
        String pattern;
        if (currentLocale.equals(Locale.US)) {
            pattern = "MM/dd/yyyy"; // american format
        } else {
            pattern = "dd/MM/yyyy"; //  standard format
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, currentLocale);

        return date.format(formatter);
    }

    // price management
    public String formatPrice(double amountInEuro, Currency currency) {
        double convertedAmount = amountInEuro * currency.getRate();

        //date management
        if (Locale.getDefault().equals(Locale.US)) {
            return String.format(Locale.US, "%.2f %s", convertedAmount, currency.getSymbol());
        } else {
            return String.format(Locale.FRANCE, "%.2f %s", convertedAmount, currency.getSymbol());
        }
    }
}
