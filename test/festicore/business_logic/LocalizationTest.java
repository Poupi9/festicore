package festicore.business_logic;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import festicore.utility_locale.FormatService;
import festicore.enums.Currency;
import festicore.utility_locale.Money;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Locale;

public class LocalizationTest {

    private Locale originalLocale;

    @BeforeEach
    public void setUp() {
        // save my pc language
        originalLocale = Locale.getDefault();
    }

    @AfterEach
    public void tearDown() {
        // put all back
        Locale.setDefault(originalLocale);
    }

    @Test
    public void T11_shouldAdaptToUSLocaleAndCurrency() {
        System.out.println("--- test T11: internationalization ---");

        // USA mode
        Locale.setDefault(Locale.US);
        System.out.println("System Locale set to: " + Locale.getDefault());

        FormatService formatService = new FormatService();

        Money basePrice = new Money(new BigDecimal("150.00")); // 150 €
        LocalDateTime eventDate = LocalDateTime.of(2025, 7, 15, 20, 0); // 15 Juillet


        // convertion in usd
        String formattedPrice = formatService.formatPrice(
                basePrice.getAmount().doubleValue(),
                Currency.USD
        );

        // us date format
        String formattedDate = formatService.formatDate(eventDate);

        System.out.println("formatted price (US): " + formattedPrice);
        System.out.println("formatted date (US): " + formattedDate);

        // price verification
        assertEquals("165.00 $", formattedPrice, "price must use a decimal point and the symbol $");

        // date format verification
        assertEquals("07/15/2025", formattedDate, "the date must be in the format MM/dd/yyyy");

        System.out.println(" test T11 correct ");
    }
}
