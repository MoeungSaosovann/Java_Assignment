package org.assignment_group_1.backend_api.exception;

import java.time.Instant;
import java.util.Map;

public record ApiError(Instant timestamp, int status, String message, String path,
                       Map<String, String> errors) {}
