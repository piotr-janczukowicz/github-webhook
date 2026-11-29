package io.github.piotr_janczukowicz.github.webhook.repository;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryEditedChangesTopics;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody defaultBranch,
        @Nullable GitHubWebhookProjectCardEditedChangesNote description,
        @Nullable GitHubWebhookProjectCardEditedChangesNote homepage,
        @Nullable GitHubWebhookRepositoryEditedChangesTopics topics) {}
