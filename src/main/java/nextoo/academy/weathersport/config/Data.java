package nextoo.academy.weathersport.config;

import lombok.Setter;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.exception.ParsingFailException;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.util.StringUtils;


public class Data {

    private static final Data INSTANCE = new Data();
    @Setter
    private String cityName = null;
    private Integer howMuchDays  = null;

    Data() {}

    public static Data getInstance() {
        return INSTANCE;
    }

    public String getCityName() {
        if (cityName == null) {
            throw new NotFoundException(ConstantUtils.ERROR_GET_CITY_NAME_EMPTY);
        }
        return cityName;
    }

    public Integer getHowMuchDays() {
        if(howMuchDays == null) {
            throw new NotFoundException(ConstantUtils.ERROR_GET_HOW_MUCH_DAYS_EMPTY);
        }
        return howMuchDays;
    }

    public void setHowMuchDays(final Integer howMuchDays) {
        this.howMuchDays = howMuchDays;
    }

    public void delete() {
        cityName = null;
        howMuchDays  = null;
    }
}
