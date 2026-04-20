package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.DataResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/data")
public interface DataController {
    @PostMapping
    ResponseEntity<DataResponse> creat(@RequestBody DataRequest data);

    @DeleteMapping
    ResponseEntity<Void> deleteData();
}
