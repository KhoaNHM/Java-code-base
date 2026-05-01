package com.example.template.web;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Helpers for propagating correlation identifiers through MDC and request scope.
 */
public final class CorrelationSupport {

    public static final String HEADER = "X-Correlation-Id";
    public static final String MDC_KEY = "correlationId";
    public static final String REQUEST_ATTR = CorrelationSupport.class.getPackageName() + ".correlationId";

    private CorrelationSupport() {
    }

    /**
     * Resolves the correlation id from the request attribute set by {@link CorrelationIdFilter}.
     *
     * @param request current HTTP request
     * @return correlation id or null
     */
    public static String current(final HttpServletRequest request) {
        Object v = request.getAttribute(REQUEST_ATTR);
        return v instanceof String s ? s : null;
    }
}
