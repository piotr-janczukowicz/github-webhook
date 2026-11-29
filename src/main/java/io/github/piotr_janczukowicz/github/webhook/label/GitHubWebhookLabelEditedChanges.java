package io.github.piotr_janczukowicz.github.webhook.label;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookLabelEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody color,
        @Nullable GitHubWebhookIssuesEditedChangesBody description,
        @Nullable GitHubWebhookIssuesEditedChangesBody name) {}
