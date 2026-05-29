package org.indivaragroup.property.util;
import java.text.NumberFormat;
import java.util.Locale;

public class PropertyFormatter {
    public static String formatRupiah(double harga) {
        Locale localID = new Locale("id", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(localID);
        formatter.setMaximumFractionDigits(0);
        return formatter.format(harga).replace("Rp", "Rp ");
    }
}
