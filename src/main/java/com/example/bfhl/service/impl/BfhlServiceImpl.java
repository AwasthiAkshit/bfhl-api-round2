package com.example.bfhl.service.impl;

import com.example.bfhl.dto.BfhlRequest;
import com.example.bfhl.dto.BfhlResponse;
import com.example.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {
    private static final String USER_ID = "john_doe_17091999";
    private static final String EMAIL = "john@xyz.com";
    private static final String ROLL_NUMBER = "ABCD123";

    @Override
    public BfhlResponse processRequest(BfhlRequest request) {
        if (request == null || request.getData() == null) {
            return buildFailureResponse("Input payload must contain data array.");
        }

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<String> alphaValuesInOrder = new ArrayList<>();
        long sum = 0L;

        for (String item : request.getData()) {
            if (item == null) {
                continue;
            }
            String trimmed = item.strip();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (isWholeNumber(trimmed)) {
                if (isEven(trimmed)) {
                    evenNumbers.add(trimmed);
                } else {
                    oddNumbers.add(trimmed);
                }
                sum += Long.parseLong(trimmed);
            } else if (isAlphabetic(trimmed)) {
                String uppercaseValue = trimmed.toUpperCase();
                alphabets.add(uppercaseValue);
                alphaValuesInOrder.add(trimmed);
            } else {
                specialCharacters.add(trimmed);
            }
        }

        String concatString = buildConcatString(alphaValuesInOrder);

        return new BfhlResponse(true,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                Long.toString(sum),
                concatString,
                null);
    }

    private boolean isWholeNumber(String value) {
        if (value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean isAlphabetic(String value) {
        if (value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isLetter(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean isEven(String value) {
        try {
            long parsed = Long.parseLong(value);
            return parsed % 2L == 0L;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private String buildConcatString(List<String> alphaValues) {
        if (alphaValues.isEmpty()) {
            return "";
        }
        List<String> reversedTokens = new ArrayList<>(alphaValues);
        Collections.reverse(reversedTokens);

        StringBuilder builder = new StringBuilder();
        int position = 0;
        for (String token : reversedTokens) {
            String reversedToken = new StringBuilder(token).reverse().toString();
            for (int i = 0; i < reversedToken.length(); i++) {
                char c = reversedToken.charAt(i);
                if (position % 2 == 0) {
                    builder.append(Character.toUpperCase(c));
                } else {
                    builder.append(Character.toLowerCase(c));
                }
                position++;
            }
        }
        return builder.toString();
    }

    private BfhlResponse buildFailureResponse(String message) {
        return new BfhlResponse(false,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                "0",
                "",
                message);
    }
}
