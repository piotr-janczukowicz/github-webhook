package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssuesOpenedChanges(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssuesOpenedChangesOldIssue oldIssue,
        GitHubWebhookIssuesOpenedChangesOldRepository oldRepository) {
    public GitHubWebhookIssuesOpenedChanges {
        requireNonNull(oldRepository, "oldRepository");
    }
}
