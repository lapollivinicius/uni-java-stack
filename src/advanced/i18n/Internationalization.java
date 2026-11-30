package advanced.i18n;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Locale;
import java.util.ResourceBundle;

public class Internationalization {

    public static void main(String[] args) {

        // locale will set the local so as default locale
        Locale defaultLocale = Locale.getDefault();
        System.out.println(defaultLocale);

        // we can set a default locale to JVM
        Locale.setDefault(Locale.of("en", "US"));

        // to know witch languages and countries are available
        System.out.println(Arrays.toString(Locale.getISOLanguages()));
        System.out.println(Arrays.toString(Locale.getISOCountries()));

        // we can set a locale
        Locale ptBR = Locale.of("pt", "BR");
        Locale enUS = Locale.forLanguageTag("en-US");

        // working with resource bundle
        // this class allow us to work with different languages
        // it needs a Messages.properties at source
        // basename == prefix to .properties
        // locale == locale defined in prefix .properties
        ResourceBundle bundle = ResourceBundle.getBundle(
                "advanced.i18n.Messages"
        );

        // with resource bundle we can retrieve strings from this file
        // order: same locale -> default by OS -> no-locale-prefix (it needs have no-locale-prefix)
        // it can be searched in an object java using a class that extends ListResourceBundle
        System.out.println(bundle.getString("greetings"));

        // WORKING with messages format and large sentences

        // get our sentense
        String sentence = bundle.getString("sentence");
        System.out.println(sentence);

        // it instance a MessageFormat with our bundle and a locale
        MessageFormat messageFormat = new MessageFormat(sentence);

        // so we can format passing an object array with values
        String formatted = messageFormat.format(new Object[]{100, 100.10});
        System.out.println(formatted);

        // WORKING with number format
        double n = 1000000.00;
        // to numbers
        NumberFormat numberFormat1 = NumberFormat.getNumberInstance(
                Locale.of("pt", "BR")
        );
        // to currency
        NumberFormat numberFormat2 = NumberFormat.getCurrencyInstance(
                Locale.of("en", "US")
        );
        System.out.println(numberFormat1.format(n));
        System.out.println(numberFormat2.format(n));

        // WORKING with date format
        ZonedDateTime dateTime = ZonedDateTime.of(
                2000,
                5,
                10,
                11,
                50,
                2,
                1,
                ZoneId.of("Brazil/East")
        );
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("E dd/MM/yyyy hh:mm:ss z");
        String dateFormatted = dateTime.format(dateTimeFormatter);
        System.out.println(dateFormatted);

    }

}
