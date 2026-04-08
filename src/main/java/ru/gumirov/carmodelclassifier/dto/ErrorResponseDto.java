package ru.gumirov.carmodelclassifier.dto;

import java.time.*;
import java.util.*;

import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
public class ErrorResponseDto {

    private OffsetDateTime timestamp;

    private int status;

    private String error;

    private String message;

    private String path;

    private Map<String, String> validationErrors = new LinkedHashMap<>();

}
