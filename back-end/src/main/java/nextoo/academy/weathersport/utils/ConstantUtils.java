package nextoo.academy.weathersport.utils;

import java.time.format.DateTimeFormatter;

public class ConstantUtils {

    private ConstantUtils() {}

    public static final  String ERROR_FAIL_HOT_DAY_EXCEPTION = "Erreur : La ville éyant la température la plus chaude n'a pas été trouvée";
    public static final  String ERROR_FAIL_AVG = "Erreur : La moyenne d'humidité n'as pas pu être calculer";
    public static final  String ERROR_CITY_NAME_LONGUER = "le nom de la ville ne peut pas être plus long que 50 charactères";
    public static final  String ERROR_CITY_NAME_EMPTY = "le nom de la ville ne peut pas être vide";
    public static final  String ERROR_HOW_MUCH_DAYS_NOT_INT = "Le nombre de jours doit être donné sous la forme de chiffre";
    public static final  String ERROR_GET_HOW_MUCH_DAYS_EMPTY = "Le nombre de jours n'as pas été fourni au server";
    public static final  String ERROR_GET_CITY_NAME_EMPTY = "Le nom de la ville rechercher n'as pas été indiqué au server";
    public static final  String ERROR_WEATHER_ARGUMENT_GIVEN_IS_FALSE = "Le type de météo donné est faux. Il doit être du type : rain, sun, snow, wind";
    public static final  String ERROR_WEATHER_IN_OUT_ARGUMENT_GIVEN_IS_FALSE = "Le type de météo doit être du type : rain, sun, snow, wind. Si plusieur météo données alors les séparé avec une virgule. Le type de où doit être : indoor, outdoor";
    public static final  String ERROR_TYPE_LICENCE_REQUEST_GIVE = """
                    La requete envoiyé n'est pas complète. Le format atteundu est : 
                    
                    {
                      "firstname": "XXX",
                      "lastname": "XXX",
                      "sportName": "XXX",
                      "startDate": "XXXX-XX-XX",
                      "endDate": "XXXX-XX-XX"
                    }
                    
                    """;
    public static final  String ERROR_FAIL_JOIN_SPORT = "Erreur dans le join de la table sport et licence";
    public static final  String ERROR_FAIL_JOIN_PREFERENCES = "Erreur dans le join de la table sport et preference";
    public static final  String ERROR_NOT_BOOLEAN = "Erreur dans les valeurs fournis veuillez entrez un boolean pour les pramètres isActive, indoor et outdoor. Pour rappel un bollean s'écrit true ou false. Seul isActive est obligatoire";
    public static final  String HOUR_NOT_FOUND = "L'heure %s n'a pas été trouvé dans nos server. utilisez le format : 0H00";
    public static final  String SPORT_NOT_FOUND = "Le sport avec l'id %s n'existe pas dans la BDD";
    public static final  DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    public static final DateTimeFormatter HOUR_FORMATTER = DateTimeFormatter.ofPattern("H'H'mm");
}
