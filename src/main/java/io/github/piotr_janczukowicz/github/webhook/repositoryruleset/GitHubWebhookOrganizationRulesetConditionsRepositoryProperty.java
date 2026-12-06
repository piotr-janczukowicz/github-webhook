package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookOrganizationRulesetConditionsRepositoryProperty(
        @Nullable List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> include,
        @Nullable List<GitHubWebhookRepositoryRulesetPropertyTargetingDefinition> exclude) {}
