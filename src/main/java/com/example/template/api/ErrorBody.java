package com.example.template.api;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Machine-oriented error code plus a safe message for clients.
 *
 * @param code       stable application error code
 * @param message    user-safe description (no stack traces or internals)
 * @param requestId  correlation / request identifier for support
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorBody(String code, String message, String requestId) {
}
