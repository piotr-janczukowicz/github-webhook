package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryEditedChangesTopics;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges(
        @Nullable GitHubWebhookProjectCardEditedChangesNote conditionType,
        @Nullable GitHubWebhookProjectCardEditedChangesNote target,
        @Nullable GitHubWebhookRepositoryEditedChangesTopics include,
        @Nullable GitHubWebhookRepositoryEditedChangesTopics exclude) {}
