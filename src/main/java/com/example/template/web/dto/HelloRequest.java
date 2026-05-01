package com.example.template.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Sample validated request body for POST demos.
 *
 * @param name caller display name
 */
public record HelloRequest(
        @NotBlank @Size(max = 80) String name) {
}
