package hexlet.code.dto;

import hexlet.code.models.Url;
import java.time.LocalDateTime;

public record UrlWithLastCheck(
    Url url, Integer lastCheckStatusCode, LocalDateTime lastCheckCreatedAt) {}
