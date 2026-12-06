package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRepositoryRulesetEditedChangesRules(
        @Nullable List<GitHubWebhookRepositoryRulesetRule> added,
        @Nullable List<GitHubWebhookRepositoryRulesetRule> deleted,
        @Nullable List<GitHubWebhookRepositoryRulesetEditedChangesRulesUpdated> updated) {}
