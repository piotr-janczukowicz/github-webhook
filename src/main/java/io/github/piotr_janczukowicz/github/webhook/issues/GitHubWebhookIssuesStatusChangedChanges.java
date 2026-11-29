package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookIssuesStatusChangedChanges(
        GitHubWebhookIssuesStatusChangedChangesStatus status,
        @Nullable GitHubWebhookIssuesStatusChangedChangesState state,
        @Nullable GitHubWebhookProjectCardEditedChangesNote stateReason) {
    public GitHubWebhookIssuesStatusChangedChanges {
        requireNonNull(status, "status");
    }
}
