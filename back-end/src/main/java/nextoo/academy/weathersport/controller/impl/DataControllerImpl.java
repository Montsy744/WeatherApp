package nextoo.academy.weathersport.controller.impl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.service.DataService;
import nextoo.academy.weathersport.controller.DataController;
import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.api.weather.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequiredArgsConstructor
public class DataControllerImpl implements DataController {

    private final DataService service;

    public ResponseEntity<DataResponse> creat(@RequestBody @Valid final DataRequest data) {
        final DataResponse response = service.newPostData(data);
        return ResponseEntity.status(CREATED).body(response);
    }

    @Override
    public ResponseEntity<Void> deleteData() {
        service.deleteData();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    public ResponseEntity<DataResponse> update(@RequestBody @Valid final DataRequest data) {
        return ResponseEntity.status(NO_CONTENT).body(service.updateData(data));
    }
}
