package nextoo.academy.weathersport.utils;

import java.time.format.DateTimeFormatter;

public class ConstantUtils {
    public final static String ERROR_FAIL_HOT_DAY_EXCEPTION = "Erreur : La ville éyant la température la plus chaude n'a pas été trouvée";
    public final static String ERROR_FAIL_AVG = "Erreur : La moyenne d'humidité n'as pas pu être calculer";
    public final static DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    public final static boolean IS_RAINY = true;
    public final static boolean IS_SUNDAY = false;
}
