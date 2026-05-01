package com.example.template.web;

import com.example.template.web.dto.HelloRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Sample REST surface — safe to delete after you add real endpoints.
 */
@RestController
@RequestMapping(path = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Sample", description = "Template demo endpoints")
public class SampleController {

    @GetMapping("/hello")
    @Operation(summary = "Returns a static greeting")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from service-template");
    }

    @PostMapping("/hello")
    @Operation(summary = "Echoes a validated name")
    public Map<String, String> helloPost(@Valid @RequestBody final HelloRequest request) {
        return Map.of("message", "Hello, " + request.name());
    }

    @GetMapping("/demo/not-found")
    @Operation(summary = "Demonstrates 404 error envelope")
    public void demoNotFound() {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nothing here");
    }
}
