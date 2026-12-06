package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder {

    private GitHubWebhookOrganizationRulesetConditionsRefName refName;

    private GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder() {}

    public static GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder builder() {
        return new GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder();
    }

    public static GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder builder(final GitHubWebhookRepositoryRulesetConditionsForRefNames from) {
        return new GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder()
                .refName(from.refName());
    }

    public GitHubWebhookRepositoryRulesetConditionsForRefNamesBuilder refName(final GitHubWebhookOrganizationRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubWebhookRepositoryRulesetConditionsForRefNames build() {
        return new GitHubWebhookRepositoryRulesetConditionsForRefNames(refName);
    }
}
