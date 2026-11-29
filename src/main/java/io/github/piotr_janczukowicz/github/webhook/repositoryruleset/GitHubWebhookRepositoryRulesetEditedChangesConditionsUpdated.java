package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdated(
        @Nullable GitHubWebhookRepositoryRulesetConditionsForRefNames condition,
        @Nullable GitHubWebhookRepositoryRulesetEditedChangesConditionsUpdatedChanges changes) {}
