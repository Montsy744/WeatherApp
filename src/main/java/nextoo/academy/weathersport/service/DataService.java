package nextoo.academy.weathersport.service;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.api.weather.DataResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DataService {

    private final Data data;

    public DataResponse newPostData(final DataRequest dataRequest) {
        data.setCityName(dataRequest.cityName());
        data.setHowMuchDays(dataRequest.numberDays());

        return new DataResponse(dataRequest.cityName(), dataRequest.numberDays());
    }

    public boolean deleteData() {
        return data.delete();
    }

    public DataResponse updateData(final DataRequest dataRequest) {
        data.setCityName(dataRequest.cityName());
        data.setHowMuchDays(dataRequest.numberDays());

        return new DataResponse(dataRequest.cityName(), dataRequest.numberDays());
    }
}
