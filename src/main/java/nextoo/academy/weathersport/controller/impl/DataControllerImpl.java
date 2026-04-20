package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.DataService;
import nextoo.academy.weathersport.controller.DataController;
import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class DataControllerImpl implements DataController {

    private final DataService service;

    public DataResponse postData(@RequestBody final DataRequest data) {
        return ResponseEntity.of(Optional.ofNullable(service.newPostData(data))).getBody();
    }

    @Override
    public ResponseEntity.BodyBuilder deleteData() {
        if(service.deleteData()) {
            return ResponseEntity.status(HttpStatus.OK);
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT);
    }
}
