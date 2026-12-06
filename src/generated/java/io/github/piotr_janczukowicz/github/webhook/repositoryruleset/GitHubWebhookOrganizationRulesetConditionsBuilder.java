package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookOrganizationRulesetConditionsBuilder {

    private GitHubWebhookOrganizationRulesetConditionsRefName refName;
    private GitHubWebhookOrganizationRulesetConditionsRepositoryName repositoryName;
    private GitHubWebhookOrganizationRulesetConditionsRepositoryId repositoryId;
    private GitHubWebhookOrganizationRulesetConditionsRepositoryProperty repositoryProperty;

    private GitHubWebhookOrganizationRulesetConditionsBuilder() {}

    public static GitHubWebhookOrganizationRulesetConditionsBuilder builder() {
        return new GitHubWebhookOrganizationRulesetConditionsBuilder();
    }

    public static GitHubWebhookOrganizationRulesetConditionsBuilder builder(final GitHubWebhookOrganizationRulesetConditions from) {
        return new GitHubWebhookOrganizationRulesetConditionsBuilder()
                .refName(from.refName())
                .repositoryName(from.repositoryName())
                .repositoryId(from.repositoryId())
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubWebhookOrganizationRulesetConditionsBuilder refName(final GitHubWebhookOrganizationRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsBuilder repositoryName(final GitHubWebhookOrganizationRulesetConditionsRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsBuilder repositoryId(final GitHubWebhookOrganizationRulesetConditionsRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsBuilder repositoryProperty(final GitHubWebhookOrganizationRulesetConditionsRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditions build() {
        return new GitHubWebhookOrganizationRulesetConditions(refName, repositoryName, repositoryId, repositoryProperty);
    }
}
