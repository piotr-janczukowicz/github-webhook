package io.github.piotr_janczukowicz.github.webhook.milestone;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMilestoneEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody description,
        @Nullable GitHubWebhookIssuesEditedChangesBody dueOn,
        @Nullable GitHubWebhookIssuesEditedChangesBody title) {}
