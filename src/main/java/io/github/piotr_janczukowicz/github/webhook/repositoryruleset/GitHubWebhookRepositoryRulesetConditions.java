package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookRepositoryRulesetConditionsForRefNames.class),
    @JsonSubTypes.Type(GitHubWebhookOrganizationRulesetConditions.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubWebhookRepositoryRulesetConditionsForRefNames.class)
public sealed interface GitHubWebhookRepositoryRulesetConditions
        permits GitHubWebhookRepositoryRulesetConditionsForRefNames, GitHubWebhookOrganizationRulesetConditions {}
