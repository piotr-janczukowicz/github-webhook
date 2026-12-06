package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder {

    private List<String> include;
    private List<String> exclude;
    private Boolean isProtected;

    private GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder() {}

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder builder() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder();
    }

    public static GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder builder(final GitHubWebhookOrganizationRulesetConditionsRepositoryName from) {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder()
                .include(from.include())
                .exclude(from.exclude())
                .isProtected(from.isProtected());
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryNameBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubWebhookOrganizationRulesetConditionsRepositoryName build() {
        return new GitHubWebhookOrganizationRulesetConditionsRepositoryName(include, exclude, isProtected);
    }
}
