package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryRulesetEditedChanges(
        @Nullable GitHubWebhookProjectCardEditedChangesNote name,
        @Nullable GitHubWebhookProjectCardEditedChangesNote enforcement,
        @Nullable GitHubWebhookRepositoryRulesetEditedChangesConditions conditions,
        @Nullable GitHubWebhookRepositoryRulesetEditedChangesRules rules) {}
