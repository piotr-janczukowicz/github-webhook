package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryRulesetEditedChangesRulesUpdatedChanges(
        @Nullable GitHubWebhookProjectCardEditedChangesNote configuration,
        @Nullable GitHubWebhookProjectCardEditedChangesNote ruleType,
        @Nullable GitHubWebhookProjectCardEditedChangesNote pattern) {}
