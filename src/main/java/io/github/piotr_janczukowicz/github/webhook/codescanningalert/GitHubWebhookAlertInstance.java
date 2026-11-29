package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookAlertInstance(
        String analysisKey,
        @Nullable String category,
        @Nullable List<String> classifications,
        @Nullable String commitSha,
        String environment,
        @Nullable GitHubWebhookAlertInstanceLocation location,
        @Nullable GitHubWebhookAlertInstanceMessage message,
        String ref,
        GitHubWebhookAlertInstanceState state) {
    public GitHubWebhookAlertInstance {
        requireNonNull(analysisKey, "analysisKey");
        requireNonNull(environment, "environment");
        requireNonNull(ref, "ref");
        requireNonNull(state, "state");
    }
}
