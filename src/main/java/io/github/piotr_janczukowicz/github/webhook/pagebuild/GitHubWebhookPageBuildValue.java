package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPageBuildValue(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commit,

        Instant createdAt,

        int duration,
        GitHubWebhookPageBuildValueError error,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser pusher,
        String status,

        Instant updatedAt,

        String url) {
    public GitHubWebhookPageBuildValue {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(error, "error");
        requireNonNull(status, "status");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
