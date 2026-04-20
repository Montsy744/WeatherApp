package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.services.DataService;
import nextoo.academy.weathersport.controller.DataController;
import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
public class DataControllerImpl implements DataController {

    private final DataService service;

    public ResponseEntity<DataResponse> creat(@RequestBody @Validated final DataRequest data) {
        return ResponseEntity.status(CREATED).body(service.newPostData(data));
    }

    @Override
    public ResponseEntity<Void> deleteData() {
        service.deleteData();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
