package nextoo.academy.weathersport.config;

import nextoo.academy.weathersport.exception.CityNameDataException;
import nextoo.academy.weathersport.exception.DataEmptyException;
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

    public String getCityName() {
        if (cityName.isEmpty()) {
            throw new DataEmptyException(ConstantUtils.ERROR_GET_CITY_NAME_EMPTY);
        }
        return cityName.get();
    }

    public Integer getHowMuchDays() {
        if(howMuchDays.isEmpty()) {
            throw new DataEmptyException(ConstantUtils.ERROR_GET_HOW_MUCH_DAYS_EMPTY);
        }
        return howMuchDays.get();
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

    public boolean delete() {
        cityName = Optional.empty();
        howMuchDays  = Optional.empty();

        return true;
    }
}
