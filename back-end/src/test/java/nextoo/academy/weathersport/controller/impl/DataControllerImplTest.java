package nextoo.academy.weathersport.controller.impl;

import nextoo.academy.weathersport.dto.request.DataRequest;
import nextoo.academy.weathersport.dto.response.api.weather.DataResponse;
import nextoo.academy.weathersport.service.DataService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DataControllerImplTest {

    @Mock
    private DataService service;

    @InjectMocks
    private DataControllerImpl controller;

    private DataRequest validRequest;
    private DataResponse dataResponse;

    @BeforeEach
    void setUp() {
        validRequest = new DataRequest("Paris", 3);
        dataResponse = new DataResponse("Paris", 3);
    }

    @Test
    void creat_shouldReturnCreated_whenRequestIsValid() {
        when(service.newPostData(any(DataRequest.class))).thenReturn(dataResponse);

        final ResponseEntity<DataResponse> result = controller.creat(validRequest);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(dataResponse, result.getBody());
    }

    @Test
    void deleteData_shouldReturnNoContent() {
        doNothing().when(service).deleteData();

        final ResponseEntity<Void> result = controller.deleteData();

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertNull(result.getBody());
    }

    @Test
    void update_shouldReturnNoContent_whenRequestIsValid() {
        when(service.updateData(any(DataRequest.class))).thenReturn(dataResponse);

        final ResponseEntity<DataResponse> result = controller.update(validRequest);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        assertEquals(dataResponse, result.getBody());
    }
}
