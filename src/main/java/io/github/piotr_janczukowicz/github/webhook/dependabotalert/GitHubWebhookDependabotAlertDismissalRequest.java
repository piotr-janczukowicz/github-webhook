package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertDismissalRequest(
        @Nullable Long id,
        @Nullable GitHubWebhookDependabotAlertDismissalRequestStatus status,
        @Nullable GitHubWebhookDependabotAlertDismissalRequestRequester requester,
        @Nullable Instant createdAt,
        @Nullable String url) {}
