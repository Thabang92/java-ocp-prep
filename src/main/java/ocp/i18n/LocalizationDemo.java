package ocp.i18n;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.*;

/** Topic: Locale, NumberFormat, MessageFormat, ResourceBundle. */
public class LocalizationDemo {
    public static void main(String[] args) {
        System.out.println(NumberFormat.getCurrencyInstance(Locale.US).format(1234.5)); // $1,234.50
        System.out.println(NumberFormat.getInstance(Locale.GERMANY).format(1234.5));    // 1.234,5
        System.out.println(NumberFormat.getPercentInstance(Locale.US).format(0.256));   // 26%

        Locale l = Locale.of("fr", "CA");                // Locale.of is preferred over the deprecated constructor
        System.out.println(l + " " + l.getLanguage() + " " + l.getCountry());          // fr_CA fr CA

        System.out.println(MessageFormat.format("{0} has {1} items", "Cart", 3));       // Cart has 3 items

        // Bundles normally live in .properties files or classes named Messages_fr.
        // Lookup order for getBundle("Messages", fr_CA): Messages_fr_CA -> Messages_fr -> default-locale -> Messages
        ListResourceBundle bundle = new ListResourceBundle() {
            @Override protected Object[][] getContents() { return new Object[][] {{"hello", "Bonjour"}}; }
        };
        System.out.println(bundle.getString("hello"));
        try { bundle.getString("missing"); }
        catch (MissingResourceException e) { System.out.println("MissingResourceException"); }
    }
}
