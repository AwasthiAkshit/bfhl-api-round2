package com.example.bfhl.controller;

import com.example.bfhl.dto.BfhlRequest;
import com.example.bfhl.dto.BfhlResponse;
import com.example.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BfhlControllerTest {
    @Test
    void shouldReturnOkResponse() {
        BfhlService service = mock(BfhlService.class);
        BfhlResponse expected = new BfhlResponse(true,
                "john_doe_17091999",
                "john@xyz.com",
                "ABCD123",
                List.of("1"),
                List.of("4"),
                List.of("A"),
                List.of("$"),
                "5",
                "Aa",
                null);

        when(service.processRequest(any(BfhlRequest.class)))
                .thenReturn(expected);

        BfhlController controller = new BfhlController(service);
        ResponseEntity<BfhlResponse> response = controller.processData(new BfhlRequest(List.of("1", "4", "a", "$")));

        assertEquals(200, response.getStatusCodeValue());
        assertSame(expected, response.getBody());
    }
}
