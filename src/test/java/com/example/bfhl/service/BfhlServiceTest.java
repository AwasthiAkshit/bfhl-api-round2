package com.example.bfhl.service;

import com.example.bfhl.dto.BfhlRequest;
import com.example.bfhl.dto.BfhlResponse;
import com.example.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlServiceTest {
    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    @Test
    void shouldProcessNumericAndTextDataCorrectly() {
        BfhlRequest request = new BfhlRequest(List.of("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        BfhlResponse response = service.processRequest(request);

        assertTrue(response.isIs_success());
        assertEquals("john_doe_17091999", response.getUser_id());
        assertEquals("john@xyz.com", response.getEmail());
        assertEquals("ABCD123", response.getRoll_number());
        assertEquals(List.of("5"), response.getOdd_numbers());
        assertEquals(List.of("2", "4", "92"), response.getEven_numbers());
        assertEquals(List.of("A", "Y", "B"), response.getAlphabets());
        assertEquals(List.of("&", "-", "*"), response.getSpecial_characters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcat_string());
    }

    @Test
    void shouldReturnEmptyResultsForLettersOnly() {
        BfhlRequest request = new BfhlRequest(List.of("A", "ABCD", "DOE"));
        BfhlResponse response = service.processRequest(request);

        assertTrue(response.isIs_success());
        assertEquals(List.of(), response.getOdd_numbers());
        assertEquals(List.of(), response.getEven_numbers());
        assertEquals(List.of("A", "ABCD", "DOE"), response.getAlphabets());
        assertEquals(List.of(), response.getSpecial_characters());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcat_string());
    }

    @Test
    void shouldReturnFailureWhenPayloadMissing() {
        BfhlResponse response = service.processRequest(null);

        assertFalse(response.isIs_success());
        assertEquals("Input payload must contain data array.", response.getMessage());
    }
}
