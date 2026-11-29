package io.github.piotr_janczukowicz.github.webhook.ping;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookHookResponse(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer code,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String message) {}
