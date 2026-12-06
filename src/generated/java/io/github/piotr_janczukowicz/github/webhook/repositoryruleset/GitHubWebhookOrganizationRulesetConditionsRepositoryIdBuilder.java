package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder {

    private List<Long> repositoryIds;

    private GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder() {}

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder builder() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder();
    }

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder builder(final GitHubWebhookOrganizationRulesetConditionsRepositoryId from) {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder()
                .repositoryIds(from.repositoryIds());
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryIdBuilder repositoryIds(final List<Long> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryId build() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryId(repositoryIds);
    }
}
