package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookAlertInstanceLocation(
        @Nullable Integer endColumn,
        @Nullable Integer endLine,
        @Nullable String path,
        @Nullable Integer startColumn,
        @Nullable Integer startLine) {}
