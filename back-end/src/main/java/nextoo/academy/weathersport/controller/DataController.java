package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.api.weather.DataResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/data")
public interface DataController {
    @PostMapping
    ResponseEntity<DataResponse> creat(@RequestBody DataRequest data);

    @DeleteMapping
    ResponseEntity<Void> deleteData();

    @PutMapping
    ResponseEntity<DataResponse> update(@RequestBody DataRequest data);
}
