package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookOrganizationRulesetConditions(
        @Nullable GitHubWebhookOrganizationRulesetConditionsRefName refName,
        @Nullable GitHubWebhookOrganizationRulesetConditionsRepositoryName repositoryName,
        @Nullable GitHubWebhookOrganizationRulesetConditionsRepositoryId repositoryId,
        @Nullable GitHubWebhookOrganizationRulesetConditionsRepositoryProperty repositoryProperty)
        implements GitHubWebhookRepositoryRulesetConditions {}
