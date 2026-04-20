package nextoo.academy.weathersport.config;

import nextoo.academy.weathersport.exception.CityNameDataException;
import nextoo.academy.weathersport.exception.NotIntegerException;
import nextoo.academy.weathersport.utils.ConstantUtils;

import java.util.Optional;

public class Data {

    private static final Data INSTANCE = new Data();
    private Optional<String> cityName = Optional.empty();
    private Optional<Integer> howMuchDays  = Optional.empty();

    Data() {}

    public static Data getInstance() {
        return INSTANCE;
    }

    public Optional<String> getCityName() {
        return cityName;
    }

    public Optional<Integer> getHowMuchDays() {
        return howMuchDays;
    }

    public void setCityName(final String cityName) {
        if (cityName == null) {
            throw new CityNameDataException(ConstantUtils.ERROR_CITY_NAME_EMPTY);
        } else if (cityName.length() > 50) {
            throw new CityNameDataException(ConstantUtils.ERROR_CITY_NAME_LONGUER);
        }
        this.cityName = Optional.of(cityName);
    }

    public void setHowMuchDays(final String howMuchDays) {
        try {
            this.howMuchDays = Optional.of(Integer.parseInt(howMuchDays));
        } catch (final NumberFormatException e) {
            throw  new NotIntegerException(ConstantUtils.ERROR_HOW_MUCH_DAYS_NOT_INT);
        }
    }
}
