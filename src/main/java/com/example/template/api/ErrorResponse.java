package com.example.template.api;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Standard JSON envelope for API failures.
 *
 * @param success always {@code false} for error payloads
 * @param error   error details safe to expose to API consumers
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(boolean success, ErrorBody error) {

    /**
     * Builds a failure response with the given fields.
     *
     * @param code       stable error code
     * @param message    safe client message
     * @param requestId  correlation id (may be null before filter runs)
     * @return error envelope
     */
    public static ErrorResponse failure(final String code, final String message, final String requestId) {
        return new ErrorResponse(false, new ErrorBody(code, message, requestId));
    }
}
