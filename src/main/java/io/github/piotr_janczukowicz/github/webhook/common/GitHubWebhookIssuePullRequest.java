package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssuePullRequest(
        @Nullable String diffUrl,
        @Nullable String htmlUrl,
        @Nullable Instant mergedAt,
        @Nullable String patchUrl,
        @Nullable String url) {}
