package ru.gumirov.carmodelclassifier.exception;

import java.time.*;
import java.util.*;

import org.springframework.http.*;
import org.springframework.stereotype.*;
import ru.gumirov.carmodelclassifier.dto.*;

@Component
public class ErrorResponseFactory {

    public ErrorResponseDto build(
        HttpStatus status,
        String message,
        String path
    ) {
        return build(status, message, path, null);
    }

    public ErrorResponseDto build(
        HttpStatus status,
        String message,
        String path,
        Map<String, String> validationErrors
    ) {
        ErrorResponseDto response = new ErrorResponseDto()
            .setTimestamp(OffsetDateTime.now())
            .setStatus(status.value())
            .setError(status.getReasonPhrase())
            .setMessage(message)
            .setPath(path);

        if (validationErrors != null) {
            response.setValidationErrors(validationErrors);
        }

        return response;
    }

}
