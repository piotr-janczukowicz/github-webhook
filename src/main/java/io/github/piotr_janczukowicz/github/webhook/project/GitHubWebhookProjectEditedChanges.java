package io.github.piotr_janczukowicz.github.webhook.project;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody body,
        @Nullable GitHubWebhookIssuesEditedChangesBody name) {}
