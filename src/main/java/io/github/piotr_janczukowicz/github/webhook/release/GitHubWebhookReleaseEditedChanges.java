package io.github.piotr_janczukowicz.github.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookReleaseEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody body,
        @Nullable GitHubWebhookIssuesEditedChangesBody name,
        @Nullable GitHubWebhookIssuesEditedChangesBody tagName,
        @Nullable GitHubWebhookReleaseEditedChangesMakeLatest makeLatest) {}
