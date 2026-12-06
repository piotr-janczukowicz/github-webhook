package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookProjectColumnEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody name) {}
