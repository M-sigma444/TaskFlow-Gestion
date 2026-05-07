package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

    private static final String FORMAT = "dd/MM/yyyy";

    // Conversion de Date en String
    
    public static String dateToString(Date date) {
        if (date == null) return "N/A";
        return new SimpleDateFormat(FORMAT).format(date);
    }

    // Vérifie si la date est dans le passé

    public static boolean estDepasse(Date date) {
        return new Date().after(date);
    }
    
    // nombre des jours restants

    public static long joursRestants(Date date) {
        long diff = date.getTime() - new Date().getTime();
        return diff / (1000 * 60 * 60 * 24);
    }
}